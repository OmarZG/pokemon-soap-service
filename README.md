# Pokemon SOAP Service

Servicio SOAP desarrollado con Spring Boot que consume la API REST de PokeAPI y registra todas las peticiones en una base de datos H2.

## 📋 Requisitos

- Java 21
- Maven 3.6+
- IDE (IntelliJ IDEA, Eclipse, VS Code)

## 🏗️ Estructura del Proyecto

```
src/
├── main/
│   ├── java/com/pokemon/
│   │   ├── config/
│   │   │   └── WebServiceConfig.java
│   │   ├── dto/
│   │   │   ├── LocationEncounterDTO.java
│   │   │   └── PokemonDTO.java
│   │   ├── endpoint/
│   │   │   └── PokemonEndpoint.java
│   │   ├── entity/
│   │   │   └── RequestLog.java
│   │   ├── repository/
│   │   │   └── RequestLogRepository.java
│   │   ├── service/
│   │   │   ├── PokeApiService.java
│   │   │   └── RequestLogService.java
│   │   └── PokemonSoapApplication.java
│   └── resources/
│       ├── pokemon.xsd
│       └── application.properties
└── pom.xml
```

## 🚀 Instalación y Ejecución

### Paso 1: Crear estructura de directorios

Descargar / clonar repo: git clone https://github.com/OmarZG/pokemon-soap-service

### Paso 2: Generar clases JAXB desde XSD

```bash
mvn clean compile
```

Esto generará automáticamente las clases necesarias para SOAP en `src/main/java/com/pokemon/ws/`.

### Paso 3: Ejecutar la aplicación

```bash
mvn spring-boot:run
```

La aplicación estará disponible en: `http://localhost:8080`

## 📝 Endpoints SOAP Disponibles

El WSDL está disponible en: `http://localhost:8080/ws/pokemon.wsdl`

### Métodos disponibles:

1. **getAbilities** - Obtiene las habilidades del Pokémon
2. **getBaseExperience** - Obtiene la experiencia base
3. **getHeldItems** - Obtiene los items que puede sostener
4. **getId** - Obtiene el ID del Pokémon
5. **getName** - Obtiene el nombre del Pokémon
6. **getLocationAreaEncounters** - Obtiene las ubicaciones de encuentro

## 🧪 Probar el Servicio

### Opción 1: Con cURL

```bash
curl -X POST \
  http://localhost:8080/ws \
  -H 'Content-Type: text/xml' \
  -d '<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:ws="http://pokemon.com/ws">
    <soapenv:Header/>
    <soapenv:Body>
        <ws:getAbilitiesRequest>
            <ws:pokemon>pikachu</ws:pokemon>
        </ws:getAbilitiesRequest>
    </soapenv:Body>
</soapenv:Envelope>'
```

### Opción 2: Con Postman

1. Crear nueva request tipo POST
2. URL: `http://localhost:8080/ws`
3. Headers: `Content-Type: text/xml`
4. Body (raw XML): Usar los ejemplos del archivo `test-soap-request.xml`

### Opción 3: Con SoapUI

1. Crear nuevo proyecto SOAP
2. Initial WSDL: `http://localhost:8080/ws/pokemon.wsdl`
3. Usar las requests generadas automáticamente

## 🗄️ Base de Datos H2

### Acceso a la consola H2:

- URL: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:pokemondb`
- Username: `sa`
- Password: (dejar en blanco)

### Consultar logs de peticiones:

```sql
SELECT * FROM request_logs ORDER BY request_date DESC;
```

Cada registro contiene:
- `id`: ID autoincremental
- `ip_origin`: IP del cliente que realizó la petición
- `request_date`: Fecha y hora de la petición
- `method_executed`: Método SOAP ejecutado
- `pokemon_name`: Nombre del Pokémon consultado

## 📊 Ejemplos de Respuesta

### getAbilities (Pikachu)

```xml
<SOAP-ENV:Envelope xmlns:SOAP-ENV="http://schemas.xmlsoap.org/soap/envelope/">
    <SOAP-ENV:Body>
        <ns2:getAbilitiesResponse xmlns:ns2="http://pokemon.com/ws">
            <ns2:ability>static</ns2:ability>
            <ns2:ability>lightning-rod</ns2:ability>
        </ns2:getAbilitiesResponse>
    </SOAP-ENV:Body>
</SOAP-ENV:Envelope>
```

### getBaseExperience (Charizard)

```xml
<SOAP-ENV:Envelope xmlns:SOAP-ENV="http://schemas.xmlsoap.org/soap/envelope/">
    <SOAP-ENV:Body>
        <ns2:getBaseExperienceResponse xmlns:ns2="http://pokemon.com/ws">
            <ns2:baseExperience>267</ns2:baseExperience>
        </ns2:getBaseExperienceResponse>
    </SOAP-ENV:Body>
</SOAP-ENV:Envelope>
```

## 🔧 Tecnologías Utilizadas

- **Spring Boot 3.5.7** - Framework principal
- **Spring Web Services** - Para implementar SOAP
- **Spring WebFlux (WebClient)** - Para consumir API REST
- **Spring Data JPA** - Para persistencia de datos
- **H2 Database** - Base de datos en memoria
- **JAXB** - Para binding XML/Java
- **Lombok** - Para reducir boilerplate code

## 📌 Características Principales

✅ Endpoints SOAP completamente funcionales
✅ Consumo de API REST con WebClient
✅ Registro automático de peticiones en BD
✅ Captura de IP de origen del cliente
✅ Registro de fecha/hora de cada petición
✅ Base de datos H2 con consola web
✅ WSDL generado automáticamente
✅ Manejo de errores

## 🐛 Troubleshooting

### Error: "No se generan las clases JAXB"

Ejecuta:
```bash
mvn clean install -U
```

### Error: "Cannot resolve symbol GetAbilitiesRequest"

Las clases se generan en el paquete `com.pokemon.ws`. Asegúrate de que Maven haya ejecutado el plugin JAXB correctamente.

### Error al conectar con PokeAPI

Verifica tu conexión a internet y que la URL `https://pokeapi.co` esté accesible.
