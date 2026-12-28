# Currency API (Activity 3: manage currencies)

REST API for the currencies of an IT sales management application, built with Spring Boot, Spring MVC
(`@RestController`) and Spring Data JPA.

## Requirements

Java 17+ and Maven. No database setup is needed: H2 in memory is the default.

## Run

    cd backend
    mvn spring-boot:run        # http://127.0.0.1:8081

For MySQL (database `sales` on 127.0.0.1:13307), set `DB_USER` and `DB_PASSWORD`, then:

    mvn spring-boot:run -Dspring-boot.run.profiles=mysql

## Endpoints

| Method | Path                   | Success             | Errors        |
|--------|------------------------|---------------------|---------------|
| GET    | `/api/currencies`      | 200, sorted by code |               |
| GET    | `/api/currencies/{id}` | 200                 | 404           |
| POST   | `/api/currencies`      | 201 + `Location`    | 400, 409      |
| PUT    | `/api/currencies/{id}` | 200                 | 400, 404, 409 |
| DELETE | `/api/currencies/{id}` | 204                 | 404, 409      |

    curl -i -X POST http://127.0.0.1:8081/api/currencies \
      -H 'Content-Type: application/json' -d '{"code":"USD","minorUnits":2}'

`code` is 3 letters and unique. `minorUnits` is a whole number from 0 to 4.

Errors look like `{"code":"DUPLICATE_CODE","message":"USD already exists."}`. The codes are `INVALID_CURRENCY`,
`INVALID_CODE`, `INVALID_MINOR_UNITS`, `CURRENCY_NOT_FOUND`, `DUPLICATE_CODE` and `CURRENCY_IN_USE`.

## Test

With the API running (Node 18+): `node tools/smoke-test.mjs`

## Layout

`entities`, `repository`, `metier` (business rules) and `services` (REST), under
`backend/src/main/java/com/example/sales`.

See `INTEGRATION.md` to merge this module into the shared application.
