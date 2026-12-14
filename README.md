# InstaAid – Integrated Healthcare Coordination Platform

This project is a full-stack healthcare coordination application designed as a BTech major project and research demonstration.

## Project structure

- `instaaid/backend` – Spring Boot REST API and MySQL-backed backend
- `instaaid/frontend` – HTML, CSS, and JavaScript frontend
- `instaaid/database` – SQL schema and seed scripts

## Implemented phases

The initial project setup includes:

- Maven-based Spring Boot backend
- Spring Security and JWT foundation
- MySQL datasource configuration
- Backend application bootstrap
- Frontend folder scaffold
- Database directory scaffold
- Provider matching API with distance-aware, availability-aware ranking
- Patient booking API with authenticated booking history
- Patient dashboard provider search and booking workflow
- Explainable provider match results with rating, distance, and fit score

## Provider matching and booking API

Provider matching is available through `POST /api/matching/search`. The request accepts
`serviceType`, `city`, an optional `specialization`, and patient coordinates. Results include
provider availability, distance, rating, match score, and a human-readable explanation.

Authenticated patients can create a booking through `POST /api/patient/bookings` and load
their booking history from `GET /api/patient/bookings`.

## Run backend

1. Ensure MySQL is running locally.
2. Create a database named `instaaid_db` or let the app create it automatically.
3. From the backend folder, run:

```bash
mvn clean install
mvn spring-boot:run
```

## Database configuration

Set the environment variables listed in `.env.example` before starting the backend. The application
requires `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`, and `JWT_SECRET`; `.env` files are not loaded
automatically by Spring Boot.

```bash
export PORT=8080
export DB_URL='jdbc:mysql://localhost:3306/instaaid_db?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC'
export DB_USERNAME=your_mysql_username
export DB_PASSWORD=your_mysql_password
export JWT_SECRET='generate-a-random-secret-of-at-least-32-characters'
```

On Windows PowerShell:

```powershell
$env:PORT="8080"
$env:DB_URL="jdbc:mysql://localhost:3306/instaaid_db?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC"
$env:DB_USERNAME="your_mysql_username"
$env:DB_PASSWORD="your_mysql_password"
$env:JWT_SECRET="generate-a-random-secret-of-at-least-32-characters"
```

## Render deployment

Create a Render Web Service using the repository root as the Docker build context and the root
`Dockerfile`. Add `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`, and `JWT_SECRET` as Render environment
variables. `DB_URL` must be the JDBC URL for a MySQL 8.0 database; run
`database/schema.sql` against that database before starting the service. The app uses the Render
`PORT` value when provided. Hibernate remains configured with `ddl-auto=update` to preserve the
existing schema initialization behavior. Set the Render health check path to `/api/health`.

The frontend uses `https://instaaid-backend.onrender.com/api` in production and
`http://localhost:8080/api` on localhost. If the Render service is named differently, set
`window.INSTAAID_API_BASE_URL` to its `/api` URL before `js/api.js` loads. CORS is restricted to the
deployed Vercel frontend URL and local frontend development origins.

## Demo providers

Load the sample doctors and home nurses after creating the database:

```powershell
Get-Content -Raw database/seed-providers.sql | & "C:\Program Files\MySQL\MySQL Server 8.0\bin\mysql.exe" -u root -p
```

The seed contains Dr. Aisha Khan, Dr. Rajesh Mehta, Priya Nair, and Umar Khan.
Their demo application password is `password`.

## Notes

The next planned modules are provider-side booking management, care continuity plans,
prescription verification, pharmacy ordering, ambulance requests, subscriptions, and caregiver authorization.
