# Lab 6 - REST Endpoints

Spring Boot 3.3.5 / Java 20 project implementing REST endpoints for password quality and email address validity, with unit tests.

## Layout
pom.xml                 Build configuration
mvnw, mvnw.cmd          Maven wrapper
src/                    All java source code
-src/main/java/com/example/Demo/demoapplications.java : Spring boot Entry point 

-src/main/java/com/example/demo/controller/MyRestController.java: Four REST endpoints

-src/test/java/com/example/demo/controller/MyRestControllerTest.java: 7 unit tests


## Build
    .\mvnw.cmd clean package

## Test
    .\mvnw.cmd test

## Run
    .\mvnw.cmd spring-boot:run

Server will listen on http://localhost:8080

## Endpoints

| Method | Path | Parameter | Returns |
|--------|------|-----------|---------|
| GET  | /                    | -        | Good day! |
| POST | /say-hi-back         | data     | Echo: <data> |
| POST | /email-address-valid | email    | Email check: <email> is Valid/Invalid email address. |
| POST | /password-quality    | password | Password Quality: Weak/Medium/Strong (score N/6) |

## Password Scoring
Six checks, one endpoint each which include: length >=8, length >= 12, uppercase letter, lowercase letter, digit, & symbol.

## Validity 
In order to be a valid format the address need to contain an '@' & '.'

## Testing

MyRestControllerTest uses @WebMvcTest + MockMvc with 7 tests covering  happy paths and edge cases each endpoint .\mvnw.cmd test will report Tests run: 8, Failures: 0.
