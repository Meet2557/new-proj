# Air France-KLM Full Stack Platform

This repository contains a full-stack baseline for an airline management and passenger platform.

## Modules
- `backend`: Spring Boot 3 API with Flyway, JWT scaffolding, JPA entities, controller surface for all domains.
- `frontend`: React + Vite SPA with routed modules for booking, loyalty, flight status, admin, crew, cargo, and notifications.
- `docker-compose.yml`: local orchestration for Postgres, backend, and frontend.

## Quick Start
1. `docker compose up --build`
2. Backend: `http://localhost:8080/swagger-ui`
3. Frontend: `http://localhost:3000`
