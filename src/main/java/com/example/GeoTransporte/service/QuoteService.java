package com.example.GeoTransporte.service;

import com.example.GeoTransporte.dto.*;
import com.example.GeoTransporte.model.Fare;
import com.example.GeoTransporte.model.Route;
import com.example.GeoTransporte.model.RouteStop;
import com.example.GeoTransporte.model.Schedule;
import com.example.GeoTransporte.repository.FareRepository;
import com.example.GeoTransporte.repository.RouteRepository;
import com.example.GeoTransporte.repository.RouteStopRepository;
import com.example.GeoTransporte.repository.ScheduleRepository;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class QuoteService {

    private final RouteRepository routeRepo;
    private final RouteStopRepository routeStopRepo;
    private final FareRepository fareRepo;
    private final ScheduleRepository scheduleRepo;

    public QuoteService(RouteRepository routeRepo,
                        RouteStopRepository routeStopRepo,
                        FareRepository fareRepo,
                        ScheduleRepository scheduleRepo) {
        this.routeRepo = routeRepo;
        this.routeStopRepo = routeStopRepo;
        this.fareRepo = fareRepo;
        this.scheduleRepo = scheduleRepo;
    }

    public QuoteResponse quote(QuoteRequest req) {
        List<Route> routes = getRoutesByFilter(req.transport);

        List<RouteScore> candidates = new ArrayList<>();
        for (Route r : routes) {
            List<RouteStop> rs = routeStopRepo.findByRoute_IdOrderByStopOrderAsc(r.getId());
            if (rs.size() < 2) continue;

            // nearest to origin and destination among stops of this route
            NearestStop originNear = nearest(rs, req.origin.lat, req.origin.lng);
            NearestStop destNear = nearest(rs, req.destination.lat, req.destination.lng);

            if (originNear == null || destNear == null) continue;

            // require that boarding stop is before alight stop in the route order
            if (originNear.order >= destNear.order) continue;

            // basic filters: within walkable radius (e.g., 800m). You can tune.
            if (originNear.distanceMeters > 800 || destNear.distanceMeters > 800) continue;

            // score: closer is better + fewer stops between
            int stopsBetween = (destNear.order - originNear.order) + 1;
            double score = originNear.distanceMeters + destNear.distanceMeters + (stopsBetween * 10.0);

            candidates.add(new RouteScore(r, rs, originNear, destNear, score));
        }

        candidates.sort(Comparator.comparingDouble(a -> a.score));
        QuoteResponse resp = new QuoteResponse();

        for (int i = 0; i < candidates.size(); i++) {
            RouteOptionDto dto = toDto(candidates.get(i), req.dayType);
            if (i == 0) resp.best.add(dto);
            else resp.alternatives.add(dto);
        }

        return resp;
    }

    private List<Route> getRoutesByFilter(String transport) {
        if (transport == null || transport.equalsIgnoreCase("ANY")) {
            return routeRepo.findByActiveTrue();
        }
        return routeRepo.findByActiveTrueAndTypeIgnoreCase(transport);
    }

    private RouteOptionDto toDto(RouteScore c, String dayType) {
        RouteOptionDto dto = new RouteOptionDto();
        dto.routeId = c.route.getId();
        dto.routeName = c.route.getName();
        dto.type = c.route.getType();

        Fare fare = fareRepo.findByRoute_Id(c.route.getId()).orElse(null);
        FareDto fareDto = new FareDto();
        if (fare != null) {
            fareDto.cash = fare.getCash();
            fareDto.student = fare.getStudent();
            fareDto.senior = fare.getSenior();
        } else {
            fareDto.cash = 0;
        }
        dto.fare = fareDto;

        Schedule schedule = scheduleRepo.findByRoute_IdAndDayTypeIgnoreCase(c.route.getId(),
                (dayType == null ? "WEEKDAY" : dayType)).orElse(null);
        ScheduleDto schDto = new ScheduleDto();
        if (schedule != null) {
            schDto.start = schedule.getStartTime();
            schDto.end = schedule.getEndTime();
            schDto.frequencyMin = schedule.getFrequencyMin();
            dto.estimatedWaitMin = Math.max(1, schedule.getFrequencyMin() / 2);
        } else {
            schDto.start = "00:00";
            schDto.end = "23:59";
            schDto.frequencyMin = 15;
            dto.estimatedWaitMin = 7;
        }
        dto.schedule = schDto;

        RouteStop boardRS = c.routeStops.get(c.origin.orderIndex);
        RouteStop alightRS = c.routeStops.get(c.dest.orderIndex);

        dto.boardStop = new StopDto(boardRS.getStop().getId(), boardRS.getStop().getName(),
                boardRS.getStop().getLat(), boardRS.getStop().getLng());

        dto.alightStop = new StopDto(alightRS.getStop().getId(), alightRS.getStop().getName(),
                alightRS.getStop().getLat(), alightRS.getStop().getLng());

        List<RouteStop> segment = c.routeStops.subList(c.origin.orderIndex, c.dest.orderIndex + 1);
        dto.stopsInBetween = segment.stream()
                .map(x -> new StopDto(x.getStop().getId(), x.getStop().getName(), x.getStop().getLat(), x.getStop().getLng()))
                .collect(Collectors.toList());

        dto.stopCount = dto.stopsInBetween.size();
        return dto;
    }

    private NearestStop nearest(List<RouteStop> routeStops, double lat, double lng) {
        NearestStop best = null;
        for (int idx = 0; idx < routeStops.size(); idx++) {
            RouteStop rs = routeStops.get(idx);
            double d = haversineMeters(lat, lng, rs.getStop().getLat(), rs.getStop().getLng());
            if (best == null || d < best.distanceMeters) {
                best = new NearestStop(rs.getStopOrder(), idx, d);
            }
        }
        return best;
    }

    // Haversine in meters
    private double haversineMeters(double lat1, double lon1, double lat2, double lon2) {
        double R = 6371000.0;
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);
        double a = Math.sin(dLat/2) * Math.sin(dLat/2) +
                Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2)) *
                        Math.sin(dLon/2) * Math.sin(dLon/2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1-a));
        return R * c;
    }

    private static class NearestStop {
        int order;         // stopOrder value
        int orderIndex;    // index in list
        double distanceMeters;

        NearestStop(int order, int orderIndex, double distanceMeters) {
            this.order = order;
            this.orderIndex = orderIndex;
            this.distanceMeters = distanceMeters;
        }
    }

    private static class RouteScore {
        Route route;
        List<RouteStop> routeStops;
        NearestStop origin;
        NearestStop dest;
        double score;

        RouteScore(Route route, List<RouteStop> routeStops, NearestStop origin, NearestStop dest, double score) {
            this.route = route;
            this.routeStops = routeStops;
            this.origin = origin;
            this.dest = dest;
            this.score = score;
        }
    }
}