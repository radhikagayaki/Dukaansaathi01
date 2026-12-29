# Dukaansaathi — deployment package

This package combines the previously shared Dukaansaathi Spring Boot project with the latest standalone Java and HTML files available in the conversation Library at the time this package was assembled.

## Stack
- Java / Spring Boot
- Spring Security with session-based login
- Spring Data MongoDB
- MongoDB Atlas (external database)
- HTML, CSS, JavaScript and Bootstrap pages served from `src/main/resources/static`

## Before deploying
1. Review the Google Web Risk / Safe Browsing finding and identify the exact flagged URL and reason. Do not redeploy the previously flagged service or a copy until the cause has been addressed and the site status is clear. Repackaging alone does not clear a Web Risk flag.
2. Inspect the source and dependencies. This package is not a security audit and is not a guarantee of zero build/runtime errors.
3. Create/confirm a MongoDB Atlas database user and allow network access from the hosting provider. Prefer the provider's supported outbound IP allow-listing where available.
4. Set `MONGODB_URI` in the hosting provider's environment variables. Never put production credentials in GitHub or this ZIP.

## Railway configuration
- Connect the GitHub repository containing the extracted project root (the folder with `pom.xml`).
- Build command: `mvn -B clean package -DskipTests`
- Start command: `java -jar target/dukaansaathi-1.0.0.jar`
- Add `MONGODB_URI` as a Railway variable.
- `server.port=${PORT:8081}` reads the platform-provided port and falls back to 8081 locally.

## Local run
Requires a compatible JDK and Maven, plus a reachable MongoDB instance.

```bash
mvn clean package
MONGODB_URI='mongodb://localhost:27017/dukaansaathi' java -jar target/dukaansaathi-1.0.0.jar
```

Then open `http://localhost:8081/`.

## Important validation note
The assembly environment did not have Maven installed and only had JDK 21, while the project's `pom.xml` targets Java 25. Therefore a Maven compile/test could not be executed here. Validate the build in a Java 25 Maven environment before production deployment, then test registration, login/session persistence, all CRUD APIs, billing/stock deduction, payments, expiry and customer isolation.
