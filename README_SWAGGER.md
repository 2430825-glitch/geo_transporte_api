# GeoTransporte API - Documentación Swagger

## 🚀 API de Cotización de Transporte Público en Tulancingo

Esta API REST permite cotizar rutas de transporte público calculando las mejores opciones entre dos puntos geográficos.

## 📚 Documentación con Swagger

Una vez que inicies la aplicación, puedes acceder a la documentación interactiva de Swagger UI en las siguientes URLs:

### Swagger UI (Interfaz Interactiva)
```
http://localhost:8080/swagger-ui.html
```
O también:
```
http://localhost:8080/swagger-ui/index.html
```

### OpenAPI JSON
```
http://localhost:8080/api-docs
```

### OpenAPI YAML
```
http://localhost:8080/api-docs.yaml
```

## 🎯 Endpoints Disponibles

### 1. **POST** `/api/quote` - Cotizar Ruta
Calcula las mejores opciones de rutas de transporte público entre dos puntos.

**Request Body Example:**
```json
{
  "origin": {
    "lat": 20.0853,
    "lng": -98.3633
  },
  "destination": {
    "lat": 20.0920,
    "lng": -98.3700
  },
  "dayType": "WEEKDAY",
  "transport": "ANY"
}
```

**Parámetros:**
- `origin` (requerido): Coordenadas del punto de origen
- `destination` (requerido): Coordenadas del punto de destino
- `dayType` (opcional): Tipo de día (`WEEKDAY`, `SAT`, `SUN`) - Por defecto: `WEEKDAY`
- `transport` (opcional): Tipo de transporte (`COLECTIVA`, `AUTOBUS`, `ANY`) - Por defecto: `ANY`

### 2. **GET** `/api/health` - Health Check
Verifica que la API esté funcionando correctamente.

## 🛠️ Cómo Iniciar la Aplicación

### Opción 1: Usando Maven Wrapper
```bash
.\mvnw.cmd spring-boot:run
```

### Opción 2: Ejecutar el JAR
```bash
.\mvnw.cmd clean package -DskipTests
java -jar target\GeoTransporte-0.0.1-SNAPSHOT.jar
```

### Opción 3: Desde IntelliJ IDEA
1. Abre la clase `GeoTransporteApplication.java`
2. Haz clic derecho → Run 'GeoTransporteApplication'
3. O presiona `Shift + F10`

## 📋 Requisitos

- Java 17 o superior
- MySQL 8.0 o superior
- Puerto 8080 disponible

## 🗄️ Configuración de Base de Datos

Asegúrate de tener MySQL corriendo y la base de datos configurada:

```sql
CREATE DATABASE tulancingo_transporte;
```

La aplicación creará automáticamente las tablas necesarias gracias a `spring.jpa.hibernate.ddl-auto=update`.

## 🧪 Probar la API con Swagger UI

1. Inicia la aplicación
2. Abre tu navegador en `http://localhost:8080/swagger-ui.html`
3. Expande el endpoint que quieras probar
4. Haz clic en "Try it out"
5. Ingresa los parámetros de ejemplo
6. Haz clic en "Execute"
7. Verás la respuesta con el código de estado, headers y body

## 📦 Tecnologías Utilizadas

- **Spring Boot 3.2.3** - Framework principal
- **Spring Data JPA** - Persistencia de datos
- **MySQL Connector** - Driver de base de datos
- **SpringDoc OpenAPI 2.3.0** - Documentación Swagger
- **Hibernate Validator** - Validación de datos
- **Logback** - Sistema de logging

## 📝 Notas Adicionales

- La documentación de Swagger se genera automáticamente basada en las anotaciones en el código
- Puedes descargar la especificación OpenAPI en formato JSON o YAML para usarla con otras herramientas
- Todos los DTOs están documentados con ejemplos y descripciones
- La validación de datos se hace automáticamente usando Bean Validation

## 🔗 Enlaces Útiles

- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **API Docs**: http://localhost:8080/api-docs
- **Health Check**: http://localhost:8080/api/health

---

¡Listo! Ahora puedes probar todos tus endpoints de forma interactiva desde Swagger UI. 🎉

