# Lab 6 — REST Endpoints (Spring Boot)

CSE 2102 Software Engineering — Lab 6

## What it does

A Spring Boot REST controller exposing four endpoints: a root greeting, an echo
endpoint, an email-address validity check, and a password-quality scorer. The
password scorer awards up to 6 points (length >= 8, length >= 12, has
uppercase, has lowercase, has digit, has symbol) and maps the score to
Weak (0-3), Medium (4), or Strong (5-6).

## Endpoints

| Method | Path | Param | Returns |
|--------|------|-------|---------|
| GET  | / | - | Good day! |
| POST | /say-hi-back | data (optional, default Enjoy your day!) | Echo: data |
| POST | /email-address-valid | email | Valid if it contains @ and . |
| POST | /password-quality | password | Weak / Medium / Strong with score x/6 |

## Run

    cd Lab-06-SpringREST
    mvn spring-boot:run

Server listens on http://localhost:8080.

## Test

    mvn test

Test class: MyRestControllerTest (JUnit, Spring Boot Test).

## Try it

    curl.exe -X POST "http://localhost:8080/password-quality?password=Abcdef123!"
    curl.exe -X POST "http://localhost:8080/email-address-valid?email=a@b.com"
    curl.exe -X POST "http://localhost:8080/say-hi-back?data=hello"

## Architecture

Client (curl / browser) sends HTTP to MyRestController. The controller has four
handler methods (getRoot, say_hi_back, isEmailValid, passwordQuality). Each
validates its input and returns a plain-text response. With @RestController
there is no separate view layer: the response body is the view.

### Pattern discussion

- MVC / Controller pattern: MyRestController is the controller layer. It takes
  HTTP parameters via @RequestParam, runs the validation / scoring logic, and
  returns a plain-text response. With a REST @RestController there is no view
  layer — the response body is the view.
- Single responsibility: each endpoint is one small method with one job.
- Testability: JUnit tests call the controller through Spring Boot Test's
  request helpers, so the HTTP contract is verified without a browser.

## Architecture Diagram

+----------------+         HTTP          +----------------------+
| curl / browser | --------------------> |   MyRestController   |
+----------------+                       |                      |
                                         | GET  /               |
                                         | POST /say-hi-back    |
                                         | POST /email-valid    |
                                         | POST /password-q     |
                                         +----------+-----------+
                                                    |
                                                    v
                                         +----------------------+
                                         | plain-text response  |
                                         +----------------------+
