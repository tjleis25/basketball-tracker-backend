# Basketball Development Tracker — Backend

## Overview

A RESTful backend API for a Basketball Development Tracker designed
to help athletes monitor their skill development, track performance,
and measure progress over time.

The application is under active development, with an initial focus
on player management and a roadmap toward shooting analytics,
training sessions, and performance visualization.

## Technology Stack

- Kotlin
- Spring Boot
- Spring Data JPA
- Hibernate
- PostgreSQL
- Gradle
- Java 21
- JUnit 5
- Mockito

## Companion Frontend

The frontend is built using React, TypeScript, and Vite.

[Basketball Development Tracker — Frontend](https://github.com/tjleis25/basketball-tracker-frontend)

## Architecture

The application follows a layered architecture with separation
of concerns between API endpoints, business logic, and data access.

```text
React / TypeScript Frontend
            ↕
      REST Controller
            ↕
       Service Layer
            ↕
      Repository Layer
            ↕
        PostgreSQL
```

### Architectural Highlights

- RESTful API design
- Separation of entities and DTOs
- Dependency injection
- Centralized exception handling
- Request validation
- Environment-based database configuration
- Entity-to-DTO mapping
- Repository-based data persistence

## Implemented Features

- Create, retrieve, update, and delete players
- Partial player updates
- Persistent player data
- Request validation
- Structured API error responses
- Resource-not-found handling
- CORS configuration for frontend integration
- Initial automated backend tests

## API Endpoints

| Method | Endpoint            | Description               |
|--------|---------------------|---------------------------|
| GET    | `/api/players`      | Retrieve all players      |
| POST   | `/api/players`      | Create a player           |
| PUT    | `/api/players/{id}` | Update a player           |
| PATCH  | `/api/players/{id}` | Partially update a player |
| DELETE | `/api/players/{id}` | Delete a player           |

## Example API Request

POST `/api/players`

```json
{
  "name": "Sample Player",
  "position": "Point Guard"
}
```

## Getting Started

### Prerequisites

- Java 21
- PostgreSQL
- Git

The Gradle wrapper is included in the repository.

### Database Setup

Create a PostgreSQL database named `basketball_tracker`.

Configure the following environment variables:

| Variable    | Description                      |
|-------------|----------------------------------|
| DB_USERNAME | PostgreSQL username              |
| DB_PASSWORD | PostgreSQL password, if required |
| DB_URL      | Optional database connection URL |

The default database URL is:

```text
jdbc:postgresql://localhost:5432/basketball_tracker
```

### Run the Application

With PostgreSQL running and the environment variables configured:

```bash
./gradlew bootRun
```

The API is available at:

```text
http://localhost:8080/api/players
```

## Testing

```bash
./gradlew clean test
```

The current test suite includes service-layer unit testing
with Mockito and a Spring Boot application context test.

The application context test currently requires a running
PostgreSQL database and valid database configuration.

## Development Roadmap

- [x] Initialize backend architecture
- [x] Configure PostgreSQL persistence
- [x] Implement player management API
- [x] Implement request validation
- [x] Implement centralized exception handling
- [x] Integrate with React frontend
- [x] Establish initial automated tests
- [ ] Implement shooting session management
- [ ] Track shooting makes, attempts, and percentages
- [ ] Implement historical performance analytics
- [ ] Expand automated test coverage
- [ ] Configure isolated test database
- [ ] Implement authentication and authorization
- [ ] Configure CI/CD pipelines
- [ ] Prepare for production deployment
- [ ] Support future mobile application integration

## Project Status

Actively under development. The current implementation
establishes the foundational backend architecture and
player management capabilities for a larger basketball
performance tracking platform.
