# TripSync

TripSync is a group travel planning application. Its backend is being built with
Java and Spring Boot, and the frontend is being built with React and Tailwind CSS.

## Project structure

```text
.
├── frontend/    # React + Tailwind CSS frontend (in progress)
└── tripsync/    # Spring Boot backend
```

## Current functionality

The backend domain and database migrations cover:

- User accounts and trip ownership
- Trips, trip members, and invitations
- Date-based itineraries and activities
- Trip expenses and per-member expense splits
- Member balances and settlement records

The backend currently contains domain, persistence, and service code. REST API
controllers and the frontend application are not yet present in the repository.

## Technology

### Frontend

- React
- Tailwind CSS

### Backend

- Java 21
- Spring Boot 4
- Spring Data JPA
- MySQL
- Flyway database migrations
- Maven

## Prerequisites

- Java 21
- MySQL
- Node.js and npm (when setting up the frontend)

## Run the backend

1. Create a MySQL database named `tripsync_db`.
2. From the `tripsync/` directory, configure the database connection with
   environment variables:

   ```powershell
   $env:DB_URL = "jdbc:mysql://localhost:3306/tripsync_db"
   $env:DB_USERNAME = "your_mysql_username"
   $env:DB_PASSWORD = "your_mysql_password"
   ```

3. Start the application from the `tripsync/` directory:

   ```powershell
   .\mvnw.cmd spring-boot:run
   ```

The backend runs on `http://localhost:8080`. Flyway applies the SQL migrations
from `tripsync/src/main/resources/db.migration` at startup.

## Frontend

The `frontend/` directory is currently empty. Once the React app and its npm
scripts are added, install its dependencies from that directory with
`npm install` and run it using the development script defined in its
`package.json`.
