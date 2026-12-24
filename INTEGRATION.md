# Currency module: integration guide (Activity 3)

## Status
- The application has been run successfully with the real backend and frontend.
- Built for Spring Boot 3.5.x, Java 17+, Jersey (`@Path`).

## Check a running backend
`node tools/smoke-test.mjs` (Node 18+). It creates and then deletes a test currency.

## Run standalone
    cd backend  && mvn spring-boot:run          # http://127.0.0.1:8081
    cd frontend && npm install && npm run dev   # http://localhost:5173   (only with the full project: the frontend is not in this repository)

## Merge into the coordinator's app
1. Copy `entities`, `repository`, `metier`, `services` and `CurrencyModuleConfig.java`.
   Do NOT copy `SalesApplication`, `StandaloneJerseyConfig` or the `.properties` files.
2. Add `spring-boot-starter-jersey` and `spring-boot-starter-data-jpa` to the pom.
3. Set `spring.jersey.type=filter`. If the host has no Spring MVC, also set
   `server.servlet.register-default-servlet=true`, or every request returns 404.
4. The host needs one `ResourceConfig` bean. If it has none, copy `StandaloneJerseyConfig` after all.
   If Jersey shares the app with Spring MVC or static files, that bean needs
   `property(ServletProperties.FILTER_FORWARD_ON_404, true)`.
5. If the host's packages differ from `com.example.sales`, rename, and make sure they are component-,
   entity- and repository-scanned.
6. If the host already has a `Currency` entity, keep ONE copy (same three fields).
7. Frontend (kept outside the published repository): copy the whole `src/currencies/` folder, then render `<CurrenciesPage baseUrl="" />`.
   For a separate host, pass its address as `baseUrl` and set `currency.cors.allowed-origins` there.

## API contract (base `/api/currencies`, JSON)
| Request | Success | Errors |
|---|---|---|
| GET `/api/currencies` | 200, list sorted by code | |
| GET `/api/currencies/{id}` | 200 | 404 |
| POST `/api/currencies` | 201 + Location | 400, 409 |
| PUT `/api/currencies/{id}` | 200 | 400, 404, 409 |
| DELETE `/api/currencies/{id}` | 204 | 404, 409 |

Object: `{"id":1,"code":"TND","minorUnits":3}`. Both `code` and `minorUnits` are required; `minorUnits` must be a whole number from 0 to 4, otherwise 400.
Error: `{"code":"DUPLICATE_CODE","message":"TND already exists."}`

## Frontend extras
The screen includes an API playground, a request map, and guided and automatic demos. The demos create a
temporary `ZZ?` currency and delete it at the end. The Java shown by "Show code" is a copy stored in
`javaSnippets.js`: update it when the backend changes.

## For other activities
- Reference currencies with `@ManyToOne` to `com.example.sales.entities.Currency` (Product, Invoice).
  The foreign key is what blocks deleting a used currency (409 `CURRENCY_IN_USE`).
- Editing the code or decimal places of a used currency is currently allowed.
- There are no exchange rates: group money totals by currency.
- `services.json`: its format was not provided, so no entry is included.

## Notes on the design
- `Currency.java` has one private method, `readMinorUnits`, that is not in the shared UML. It handles JSON input
  only: a missing or decimal `minorUnits` is marked invalid, so the request gets 400 instead of being read as 0
  or cut to a whole number. It adds no field and no public method.
- The deployment diagram shows the combined application on the coordinator workstation. Run on its own, this
  module uses port 8081 for the API and 5173 for the React development server.
