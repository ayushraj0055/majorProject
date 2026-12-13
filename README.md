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

Set environment variables if needed:

```bash
export DB_USERNAME=root
export DB_PASSWORD=root
export JWT_SECRET=your-secret-key
```

On Windows PowerShell:

```powershell
$env:DB_USERNAME="root"
$env:DB_PASSWORD="root"
$env:JWT_SECRET="your-secret-key"
```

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
