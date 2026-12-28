# Basic Spring Boot Actuator Demo

Java 21, Spring Boot 4.0.11, and Maven. No database, authentication, or external metrics exporter is required.

The application listens on `127.0.0.1:8090` and exposes a small `/api/hello` endpoint plus selected Spring Boot Actuator endpoints for local monitoring practice.

Run from this directory:

```bash
mvn spring-boot:run
```

- http://localhost:8090/api/hello
- http://localhost:8090/actuator/health
- http://localhost:8090/actuator/info
- http://localhost:8090/actuator/metrics
- http://localhost:8090/actuator/metrics/demo.hello.requests
- http://localhost:8090/actuator/health/liveness
- http://localhost:8090/actuator/health/readiness

Call `/api/hello` repeatedly to increase the `demo.hello.requests` counter. The custom `demoDependency` health indicator is controlled by `DEMO_DEPENDENCY_AVAILABLE` and is included in the readiness group.

To simulate an unavailable dependency, set the environment variable before starting the application:

```powershell
$env:DEMO_DEPENDENCY_AVAILABLE = "false"
mvn spring-boot:run
```

Reset it to `true` (or remove the variable) before starting the application again.

Notes:

- Only `health`, `info`, and `metrics` Actuator endpoints are exposed.
- Health details are enabled to make the demo easier to inspect; do not expose these unauthenticated endpoints publicly.
- The project package command was attempted successfully up to dependency resolution, but local Maven cache access is currently blocked by a permissions error under `%USERPROFILE%\\.m2`.
