# Login session and 403 troubleshooting

The login endpoint now creates an HTTP session and saves the Spring Security context in that session. The Postman cookie jar should retain the `JSESSIONID` cookie automatically.

## Recommended test order
1. Start the application on port `8081`.
2. Send `POST /api/auth/login` with your registered email/password.
3. In Postman, confirm the response has a `Set-Cookie` header.
4. Send `GET /api/auth/me` without manually changing the Cookie header. Expected: `{"authenticated":true,"email":"..."}`.
5. Send `GET /api/dashboard`.

If `/api/auth/me` says `authenticated:false` or returns 403, clear the `localhost` cookies in Postman, log in again, and retry. Ensure login and protected calls use the exact same host and port (`localhost:8081`, not a mix of `127.0.0.1` and `localhost`).

If the old application is still running on port 8081, stop that process before starting this project. A restart that fails with “port already in use” does not replace the old process.

Do not share passwords, MongoDB credentials, or the value of `JSESSIONID` in screenshots/messages.
