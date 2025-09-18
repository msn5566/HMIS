# HMIS

---
**Date:** 2025-09-18 17:19:13
**Branch:** feature/HMS-1_20250918171829
---

## 📝 Project Summary

Feature: OPD Ticket Creation
Input: Patient details (unspecified in the story, but implicitly required)
Output: A newly created OPD ticket
Constraints:
* Must be written in Java 21 using Spring Boot 3.5.
* Should follow layered architecture (Controller, Service, Repository).
* Must use Maven for build.
* Data should be stored in a Mongodb database.
* Should provide API documentation using Swagger/OpenAPI.
* Unit and integration tests must be written using JUnit and Mockito.
* Must provide Dockerfile for containerization.
* Should include GitHub Actions CI workflow for build, test, and Docker image creation.
Logic:  (Not explicitly defined in the story, but implicitly:  Receive patient details, validate them, generate a unique OPD ticket number, store the ticket information in the database, and return the created ticket details.)

### 🛠️ Core Dependencies

- `org.springframework.boot:spring-boot-starter-web`
- `org.springframework.boot:spring-boot-starter-data-mongodb`
- `org.springdoc:springdoc-openapi-starter-webmvc-ui:2.1.0`
- `org.springframework.boot:spring-boot-starter-test:scope=test`
- `org.mockito:mockito-core`
- `org.projectlombok:lombok:scope=optional`

--- END ---
