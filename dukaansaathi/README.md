# Dukaansaathi

Spring Boot + MongoDB shop-management application.

## Requirements
- JDK 25 (as configured in `pom.xml`)
- Maven 3.9+
- MongoDB running locally, or set `MONGODB_URI` to your MongoDB connection string

## Run
1. Start MongoDB.
2. Open this folder as an existing Maven project in Eclipse.
3. Confirm `server.port=8081` in `src/main/resources/application.properties`.
4. Run `DukaansaathiApplication.java` as a Spring Boot application, or run `mvn spring-boot:run`.
5. Open `http://localhost:8081/login.html`.

## Authentication / Postman
- Register: `POST http://localhost:8081/api/auth/register`
- Login: `POST http://localhost:8081/api/auth/login`
- Verify session: `GET http://localhost:8081/api/auth/me`
- Dashboard: `GET http://localhost:8081/api/dashboard`
- Logout: `POST http://localhost:8081/api/auth/logout`

After login, keep the same Postman cookie jar/session. Postman must send the `JSESSIONID` returned by login on protected API requests. Do not manually copy a stale cookie from an earlier login. If you restart the application, log in again.

## Data isolation
Customer, product, bill, stock-batch, dashboard and payment-promise operations are scoped to the authenticated shopkeeper's `ownerId`. Existing MongoDB documents created before owner isolation may have no `ownerId`; those records will not appear under a shopkeeper until migrated/assigned.

## Notes
- Payment promise records are stored; automatic WhatsApp delivery and payment-gateway webhook integration are not enabled in this package.
- The project source is provided for local development. Run Maven tests/build in your Eclipse or terminal before deployment.
