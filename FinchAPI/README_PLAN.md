# FinchAPI Runtime Plan

## Summary
FinchAPI now targets a strict layered Spring Boot API that runs locally against a static JSON dummy-data file instead of JDBC. Controllers stay thin, services own business rules, validators enforce cross-entity checks, repositories handle data access, and mappers isolate DTO/domain transformations.

## Current Runtime Shape
- `controllers -> services -> validators/repositories/mappers`
- Runtime persistence is JSON-backed in-memory state loaded from `src/main/resources/dummy-data.json`
- Repository interfaces remain the service boundary
- `Json*Repository` classes are the active Spring beans for local runs
- `InMemory*Repository` classes remain simple non-Spring test doubles

## What Changed
- Simplified `pom.xml` to plain Spring Web, Validation, and Test dependencies so the project can compile locally without JDBC setup.
- Replaced startup seeding with `DummyDataStore`, which loads users, accounts, categories, budgets, and transactions from `dummy-data.json`.
- Switched the active repository implementations from hardcoded startup memory beans to JSON-backed repository beans.
- Kept services as the main business layer for ownership checks, validation coordination, balance updates, and budget calculations.
- Kept centralized exception handling and lightweight token-based auth wiring for local development.

## Dummy Data Notes
- Default data file: `classpath:dummy-data.json`
- Config key: `finch.dummy-data.location`
- Current behavior: load from JSON at startup, then allow in-memory mutations while the app is running
- Current non-goal: writing changes back to the JSON file on disk

## Remaining Expectations
- Local compile/run should use a standard JDK 21 + Maven setup.
- If dependency resolution succeeds locally, verify with:
  - `mvn clean test`
  - `mvn spring-boot:run`
- If you want persistent dummy-data writes later, add a file-write layer beneath `DummyDataStore` rather than moving business logic into services or controllers.
