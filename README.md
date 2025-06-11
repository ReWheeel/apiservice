# ReWheel API

REST API for ReWheel, an app that turns bike rides into points you can exchange
for coupons from local businesses. The Android client lives in the `appclient`
repository.

It started as a university team project and was later finished as a personal
portfolio project. See [CONTRIBUTORS.md](CONTRIBUTORS.md).

## Stack

Java 17, Spring Boot 3.4, Spring Security with JWT, PostgreSQL, Flyway, Docker.

## Run it

Only Docker is required.

```sh
cp .env.example .env      # set DB_PASSWORD and JWT_SECRET
docker compose up --build
```

The API listens on `http://localhost:8080` and creates its own database. Docker
Compose also loads a demo account: `demo@rewheel.app` / `Demo1234`.

`docker compose down` stops it and `docker compose down -v` also deletes the data.

## How points work

10 points per kilometer plus 2 per minute, doubled on paid plans. The server
measures the distance from the GPS points and ignores the totals sent by the
client. Rides under 100 meters earn nothing.

## Known limits

- Subscriptions are simulated, no payment is taken.
- Photo upload needs a Supabase project, and Google login needs an OAuth client.
- The distance comes from the phone, so a fake GPS can still cheat.
