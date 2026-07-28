# Fitness Tracker API

<p>
  <img src="https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java" />
  <img src="https://img.shields.io/badge/Spring-6DB33F?style=for-the-badge&logo=spring&logoColor=white" alt="Spring" />
  <img src="https://img.shields.io/badge/Gradle-02303A?style=for-the-badge&logo=gradle&logoColor=white" alt="Gradle" />
  <img src="https://img.shields.io/badge/Hibernate-59666C?style=for-the-badge&logo=hibernate&logoColor=white" alt="Hibernate" />
  <img src="https://img.shields.io/badge/H2_Database-4183C4?style=for-the-badge&logo=databricks&logoColor=white" alt="H2 Database" />
  <img src="https://img.shields.io/badge/MapStruct-F58220?style=for-the-badge" alt="MapStruct" />
  <img src="https://img.shields.io/badge/Lombok-9B30FF?style=for-the-badge" alt="Lombok" />
</p>

A public REST API for uploading and retrieving fitness tracker data, built with Spring Boot
and Spring Security. The service is designed to be consumed by third-party client applications
rather than a first-party frontend. Developers register with the service, register their own
applications, and receive an API key that authenticates each application against the data
endpoints. Basic applications are rate-limited and premium applications are not.

The project was built in five stages, from a bare data API to a two-tier authenticated,
rate-limited service, and it passes the full Hyperskill test suite for every stage. The
emphasis is on the authentication model and the two distinct credential types it juggles. The
fitness domain is intentionally minimal and its full specification is out of scope for this
document.

## Tech stack

- Java, Spring Boot (Gradle build)
- Spring Web — REST endpoints
- Spring Security — HTTP Basic plus a custom API-key filter, stateless
- Spring Data JPA / Hibernate — persistence
- Bean Validation — request payload constraints
- H2 — file-based database
- MapStruct — entity/DTO mapping
- Lombok — boilerplate reduction

## Security

The service runs two independent authentication schemes side by side. Human developers
authenticate with HTTP Basic to manage their account and their applications. Machine clients
authenticate with an API key to reach the tracker data endpoints. A request authenticated under
one scheme has no standing under the other.

### Developer authentication

- HTTP Basic authentication with no sessions. The API is stateless, so every request carries
  its own credentials.
- Developer credentials are persisted in the database. The email address is the login.
- Registration is open to anonymous callers. Both fields are validated on signup. The email
  must be non-null, unique, and match the email pattern. The password must be non-null and
  non-blank. A duplicate email or any invalid field is rejected with **400 Bad Request**.
- The developer profile endpoint is owner-scoped. A developer may read only the profile whose
  id matches their own. An unauthenticated caller receives **401 Unauthorized** and an
  authenticated developer requesting a different id receives **403 Forbidden**.

### Application authentication

- Each registered application is issued a unique API key at registration time. The key is the
  application's sole credential against the tracker endpoints.
- The key is a long random value rendered as a hex string, generated to be infeasible to guess
  or predict. Its length makes collisions between issued keys negligible.
- Clients present the key in the **`X-API-Key`** request header. A custom security filter added
  to the filter chain resolves the key to an application and establishes the authenticated
  principal.
- A missing or invalid key is rejected with **401 Unauthenticated**. Every uploaded record is
  stamped with the name of the publishing application, so stored data is traceable to the client
  that produced it.

### Application tiers and rate limiting

Applications are registered under one of two categories, basic or premium, chosen by the
developer at registration. The category governs throughput against the tracker endpoints.

- Basic applications are limited to one request per second, enforced with a token-bucket
  algorithm. Each application holds a personal bucket with a capacity of one token that refills
  at the fixed rate. A request consumes a token, and a request that finds an empty bucket is
  rejected with **429 Too Many Requests**.
- The limit is shared across both tracker endpoints rather than counted per endpoint, so reads
  and writes draw from the same budget.
- Premium applications are exempt from rate limiting.

### Endpoint access model

| Endpoint                     | Method | Anonymous | Developer (Basic) | Application (API key) |
|------------------------------|--------|:---------:|:-----------------:|:---------------------:|
| `/api/developers/signup`     | POST   |     ✔     |         ✔         |           –           |
| `/api/developers/{id}`       | GET    |     –     |    ✔ (own id)     |           –           |
| `/api/applications/register` | POST   |     –     |         ✔         |           –           |
| `/api/tracker`               | POST   |     –     |         –         |           ✔           |
| `/api/tracker`               | GET    |     –     |         –         |           ✔           |

### Training-project concessions

- CSRF protection is disabled to keep the stateless REST flow testable from tools like Postman.
  This is a deliberate training choice and not a recommendation for a real deployment.
- H2 console frame options are relaxed so the console renders during development.
- The Actuator shutdown endpoint is left open so the test harness can stop the running service.

## Business functionality

The fitness domain is intentionally thin and is described here only at a high level. Its full
specification lies outside the scope of this README.

- An application uploads fitness activity records. A record carries the uploader username, an
  activity name, a duration, a calorie count, and the name of the publishing application.
- The read endpoint returns all stored records as a JSON array ordered from newest to oldest.
- Developers register applications by name and description under a chosen category, and the
  developer profile lists a developer's registered applications ordered from newest to oldest.

## API surface

Access rules are in the endpoint table above.

**Developers**

- `POST /api/developers/signup` — register a new developer. Open to anonymous callers. Returns
  **201 Created** with a `Location` header pointing to the created developer.
- `GET /api/developers/{id}` — return the developer's profile together with their registered
  applications. Restricted to the owning developer.

**Applications**

- `POST /api/applications/register` — register an application under the authenticated developer
  and return its assigned API key and category.

**Tracker**

- `POST /api/tracker` — an authenticated application uploads a fitness record.
- `GET /api/tracker` — an authenticated application reads all fitness records, newest first.

## Build and run

```
./gradlew bootRun
```

## Origin

Built as the multi-stage **Fitness Tracker API** project on the Hyperskill Java backend track.
