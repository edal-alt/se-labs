# Lab 4 — HTTP Factor Server (Flask)

CSE 2102 Software Engineering — Lab 4

## What this system does

A small Flask HTTP backend. Its main job is the /factor endpoint: it takes an
integer via query string (?inINT=12) and returns its prime factors as a JSON
list. A prime input returns [n]; a composite input returns its factors with a
leading 1 — e.g. 12 -> [1, 2, 2, 3], 360 -> [1, 2, 2, 2, 3, 3, 5].

The app also includes demo routes (/, /greeting, /submit) from the course
example.

## Endpoints

| Method | Path | Query / Body | Returns |
|--------|------|--------------|---------|
| GET  | / | - | {"main endpoint": "Ack"} |
| GET  | /greeting | JSON body {"name": "..."} | {"message": "Hello ..."} |
| GET  | /factor?inINT=12 | integer inINT | {"inINT": n, "factor": [...]} — 400 on missing / non-int / non-positive |
| POST | /submit | JSON body {"name": "...", "address": "..."} | echoes name + address |

## Setup

    cd Lab-04-FlaskFactors
    python -m venv .venv
    .\.venv\Scripts\Activate.ps1
    pip install flask pytest

## Run

    python app.py

Server listens on http://localhost:5000.

Try it:

    curl.exe "http://localhost:5000/factor?inINT=12"

## Test

    pytest app_test.py -v

Covers get_factor() directly (parametrized: primes, composites, 1, 360) and
the /factor endpoint for prime (13), composite (12), missing inINT,
non-integer inINT.

```
+----------------+   GET /factor?inINT=n   +--------------------+
|    Client      | ----------------------> |  factor handler    |
+----------------+                         |  (Flask route)     |
                                           +---------+----------+
                                                     |
                                          missing / bad int?
                                            |yes -> 400 error
                                            |no
                                                     v
                                           +--------------------+
                                           |    get_factor(n)   |
                                           +---------+----------+
                                                     |
                                                     v
                                           +--------------------+
                                           | 200 JSON           |
                                           | {"inINT": n,       |
                                           |  "factor": [...]}  |
                                           +--------------------+
```

## Architecture

Client sends GET /factor?inINT=n to the factor route handler. The handler
parses and validates the query parameter, delegates the math to get_factor(),
and serializes the result to JSON. Validation failures return HTTP 400 with a
JSON error body.

## Pattern discussion

- Route/Controller: Flask's @app.route decorator maps each HTTP request to a
  handler function. The /factor handler parses and validates the query
  parameter, delegates the math to get_factor(), and serializes the result to
  JSON.
- Separation of concerns: get_factor() is a pure function with no Flask
  dependency, so it is unit-tested directly, while the HTTP layer is tested
  through Flask's app.test_client().
- Error handling as part of the contract: missing, non-integer, and
  non-positive inINT all return 400 with a descriptive message, rather than
  raising an unhandled exception.
