# Agent & Notification minimal backend

This repository contains a minimal Spring Boot backend that exposes simple CRUD endpoints for Agent and Notification.

Key points:
- H2 in-memory database (no external DB required)
- No relations or foreign keys between Agent and Notification (agentId in Notification is a plain Long)
- Controllers contain comment lines describing each method for easy Postman testing

Run:
- mvn spring-boot:run
- Open http://localhost:8080/h2-console (JDBC URL: jdbc:h2:mem:testdb) if needed

Endpoints (examples):
- POST /api/agents  -> create agent
- GET  /api/agents  -> list agents
- GET  /api/agents/{id} -> get agent
- PUT  /api/agents/{id} -> update agent
- DELETE /api/agents/{id} -> delete agent

- POST /api/notifications -> create notification
- GET  /api/notifications -> list notifications
- GET  /api/notifications/{id} -> get notification
- PUT  /api/notifications/{id} -> update notification
- DELETE /api/notifications/{id} -> delete notification
