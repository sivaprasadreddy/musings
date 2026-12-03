# Musings
A web app to share what's on your mind.

## Prerequisites
* JDK 25
* Docker and Docker Compose

## Tech Stack

| Concern | Technology |
|---|---|
| Language  | Java 25 |
| Framework | Spring Boot (Spring MVC), Spring Modulith |
| Views | Thymeleaf, HTMX |
| UI | Tailwind CSS, Font Awesome  |
| Security | Spring Security |
| Persistence | PostgreSQL, Spring Data JPA (Hibernate), Flyway migrations |
| Ops | Spring Boot Actuator, Docker / Docker Compose |
| Testing | JUnit, Testcontainers, Spring Modulith verification, ArchUnit / Taikai |
| Build | Maven |

## Using mise
[mise](https://mise.jdx.dev/) can install the required SDKs (Java, Maven) and run tasks defined in `mise.toml`.

```shell
# Trust the project's mise.toml (one-time)
$ mise trust

# Install the SDKs (Java 25 Temurin, Maven)
$ mise install

# List available tasks
$ mise tasks

# Format code and run tests
$ mise run format
$ mise run test

# Run verification checks
$ mise run verify

# Build docker image
$ mise run build_image

# Run application in docker container
$ mise run start
$ mise run stop
$ mise run restart
```
