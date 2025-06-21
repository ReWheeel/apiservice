<p align="center">
  <img src="docs/logo.png" alt="ReWheel" width="300">
</p>

# ReWheel API

![Java 17](https://img.shields.io/badge/Java_17-ED8B00?style=flat-square&logo=openjdk&logoColor=white) ![Spring Boot 3.4](https://img.shields.io/badge/Spring_Boot_3.4-6DB33F?style=flat-square&logo=springboot&logoColor=white) ![Spring Security](https://img.shields.io/badge/Spring_Security-6DB33F?style=flat-square&logo=springsecurity&logoColor=white) ![JWT](https://img.shields.io/badge/JWT-000000?style=flat-square&logo=jsonwebtokens&logoColor=white)
![PostgreSQL 16](https://img.shields.io/badge/PostgreSQL_16-4169E1?style=flat-square&logo=postgresql&logoColor=white) ![Flyway](https://img.shields.io/badge/Flyway-CC0200?style=flat-square&logo=flyway&logoColor=white) ![Hibernate](https://img.shields.io/badge/Hibernate-59666C?style=flat-square&logo=hibernate&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-2496ED?style=flat-square&logo=docker&logoColor=white) ![Swagger](https://img.shields.io/badge/Swagger-85EA2D?style=flat-square&logo=swagger&logoColor=black) ![Maven](https://img.shields.io/badge/Maven-C71A36?style=flat-square&logo=apachemaven&logoColor=white) ![Mermaid](https://img.shields.io/badge/Mermaid-FF3670?style=flat-square&logo=mermaid&logoColor=white) ![License MIT](https://img.shields.io/badge/license-MIT-green?style=flat-square)

REST API for ReWheel, an app that turns bike rides into points you can exchange
for coupons from local businesses. The Android client is in
[appclient](https://github.com/ReWheeel/appclient).

> **University project.** Built by a team of four during the first half of 2025.
> I finished it later on my own for my portfolio: permissions, points calculated
> on the server, plans, Docker and documentation. Who did what is in
> [CONTRIBUTORS.md](CONTRIBUTORS.md).

## What it does

- **Accounts.** Sign up, login with JWT, profile and two roles, `USER` and `ADMIN`.
- **Rides.** Stores the GPS points of each ride and works out its distance and points.
- **Coupons.** Local businesses offer coupons that are paid for with points, once per user.
- **Group rides.** Events with a route, a date and participants.
- **Friends.** Requests, friends list and a leaderboard by points.
- **Plans.** Free, monthly and yearly. Paid plans double the points.

## Architecture

```mermaid
flowchart LR
    app["Android app"]
    subgraph docker["Docker Compose"]
        subgraph api["Spring Boot :8080"]
            filter["JWT filter"] --> controllers["Controllers<br/>access rules"]
            controllers --> services["Services"] --> repositories["Repositories"]
        end
        db[("PostgreSQL")]
    end
    supabase["Supabase Storage<br/>(optional)"]
    google["Google OAuth<br/>(optional)"]
    osm["Nominatim"]

    app -- "JSON + token" --> filter
    repositories --> db
    services -- "profile photos" --> supabase
    services -- "place names" --> osm
    api -- "login" --> google
```

### Saving a ride

```mermaid
sequenceDiagram
    participant App as Android app
    participant API
    participant DB as PostgreSQL
    App->>API: Ride with its GPS points and duration
    API->>API: Check that the user owns the ride
    API->>API: Measure the distance between points
    API->>API: Calculate the points for the user's plan
    API->>DB: Save the ride and add the points to the balance
    API-->>App: Distance and points earned
```

### Data model

```mermaid
erDiagram
    SUSCRIPTIONS ||--o{ USERS : "plan of"
    SUSCRIPTIONS |o--o{ EVENTS : "plan of"
    USERS ||--o{ ROUTES : rides
    ROUTES ||--o{ GEO_POINTS : "made of"
    BUSINESSES ||--o{ REWARDS : offers
    USERS ||--o{ TRANSACTIONS : redeems
    REWARDS ||--o{ TRANSACTIONS : "redeemed in"
    USERS ||--o{ FRIENDSHIPS : has
    USERS ||--o{ USER_EVENTS : joins
    EVENTS ||--o{ USER_EVENTS : "joined by"

    USERS {
        uuid uuid PK
        string email UK
        bigint points
        string role "USER or ADMIN"
    }
    ROUTES {
        double distance_kilometers
        double duration_minutes
        bigint points
    }
    GEO_POINTS {
        double latitude
        double longitude
        int position "order in the ride"
    }
    REWARDS {
        string title
        bigint points "price"
        boolean status
    }
    SUSCRIPTIONS {
        string plan "BASIC, PREMIUM, PREMIUM_PLUS"
        string price
        array benefits
    }
```

## Run it

Only Docker is required, there is no need to install Java or PostgreSQL.

1. Create your local configuration:

   ```sh
   cp .env.example .env
   ```

2. Set `DB_PASSWORD` to any password and `JWT_SECRET` to the output of
   `openssl rand -base64 48`.

3. Start the API and its database:

   ```sh
   docker compose up -d --build
   ```

The API listens on `http://localhost:8080`. The first start creates the tables
and loads sample data with a demo account: `demo@rewheel.app` / `Demo1234`.

| Command | What it does |
|---|---|
| `docker compose logs -f api` | Follows the API log |
| `docker compose down` | Stops everything and keeps the data |
| `docker compose down -v` | Stops everything and deletes the data |

## Configuration

`.env` is ignored by git and must stay that way.

| Variable | Required | Use |
|---|---|---|
| `DB_PASSWORD` | Yes | PostgreSQL password |
| `JWT_SECRET` | Yes | Base64 key that signs the tokens, at least 32 bytes |
| `DB_NAME`, `DB_USER` | No | `rewheel` by default |
| `SUPABASE_URL`, `SUPABASE_KEY`, `SUPABASE_BUCKET` | No | Profile photo upload |
| `GOOGLE_CLIENT_ID`, `GOOGLE_CLIENT_SECRET` | No | Google login |

## API documentation

The endpoints are documented with Swagger UI. Once the project is running, open
`http://localhost:8080/swagger-ui.html` to browse and try them.

## Structure

```
controllers/   endpoints and access rules
service/       interfaces of the business logic, implemented in serviceImpl/
repository/    database queries
entity/        tables
dto/, mapper/  what the API receives and returns
config/        security, JWT and permissions
exception/     error responses
utils/         points and distance
```

Flyway creates the database from `src/main/resources/db`: `migration/schema` has
the tables, `migration/data` the sample data, and `demo` the demo account, which
only Docker Compose loads.

## How points work

10 points per kilometer plus 2 per minute, doubled on paid plans. The server
measures the distance from the GPS points and ignores the totals sent by the
client. Rides under 100 meters earn nothing.

## Scope

What the project covers:

- The full flow of the app, from recording a ride to redeeming a coupon.
- Access rules per user and role on every endpoint.
- A local environment that starts with one command and has sample data.

What it leaves out:

- Payments are simulated, changing the plan takes no money.
- Photo upload needs a Supabase project, and Google login needs an OAuth client.
- The GPS points come from the phone, so a fake GPS can still cheat.
- It has only been run locally, it is not deployed.

## Future work

- Real payments with Stripe or Mercado Pago.
- Detect impossible speeds and jumps in a ride to stop fake GPS.
- A panel where businesses manage their own coupons.
- A code for each redeemed coupon, so the business can validate it.
- Refresh tokens and password recovery by email.
- Automated tests and a GitHub Actions pipeline.
- Deploy it with HTTPS.

## License

[MIT](LICENSE)
