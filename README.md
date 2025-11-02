# OS-Specific Plugin Resolver
This Spring Boot (Kotlin) service models JetBrains Marketplace plugins that can have OS- and architecture-specific versions.
It exposes a REST API to register plugins and resolve the best-matching version for a given client OS/architecture.

## Goals and Design
### Goals
- Represent plugin versions with supported OS and Architecture
- Make an endpoint that gives the user the best-matching version

### Design
- Followed clean architecture principles
  - Domain layer for core models
  - Application layer for business logic
  - Infrastructure layer in memory repository
  - Presentation layer REST controller and DTO's
- The service uses an in-memory store for simplicity

## Running the App
```bash
# Build & run
./gradlew bootRun

# Run tests
./gradlew test
```

Examples of requests can be found in [plugins-api.http](src/test/resources/http/plugins-api.http)

## Tests
- **PluginVersionTest** – verifies version comparison and OS/architecture matching logic.
- **ResolverPluginVersionUseCaseTest** – ensures the latest compatible version is selected.
- **PluginControllerIntegrationTest** – tests end-to-end API behavior with MockMvc.

## Extensibility
- The repository is defined via an interface `PluginRepository` so persistence can easily be replaced with a database-backed implementation.
- The domain layer is fully independent from frameworks and can be reused or tested in isolation.
- The in-memory store could be made thread-safe or replaced with persistent storage to support concurrent or multi-user access in the future.