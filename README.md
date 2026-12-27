# CloudGuard – Intelligent Cloud Resource Monitoring & Cost Optimization

## Overview
CloudGuard is a web-based cloud resource monitoring platform designed to manage cloud resources, monitor CPU and memory utilization, and estimate resource costs through a centralized dashboard.

## Features
- Dashboard displaying total resources and estimated costs.
- Add, view, update and delete cloud resources.
- CPU usage monitoring with an 80% threshold.
- Memory usage monitoring with an 80% threshold.
- Estimated total cost calculation.
- Input validation and error handling.
- React-based interactive dashboard.

## Technology Stack

**Frontend**
- React.js
- JavaScript
- HTML
- CSS
- Vite

**Backend**
- Java
- Spring Boot
- Spring Data JPA
- Maven
- REST APIs

**Database**
- MySQL

## Project Structure
```text
CloudGuard/
├── backend/
│   ├── src/main/java/
│   ├── src/main/resources/
│   └── pom.xml
├── frontend/
│   ├── src/
│   └── package.json
├── .gitignore
└── README.md
```

## Setup Instructions

### 1. Database
- Install and start MySQL.
- Create a database named `cloudguard_db`.
- Configure your database password using the `DB_PASSWORD` environment variable.

### 2. Backend
Open a terminal:

```bash
cd backend
```

Set the database password in your terminal session, then run:

```bash
mvn spring-boot:run
```

Backend URL: `http://localhost:8082`

### 3. Frontend
Open another terminal:

```bash
cd frontend
npm install
npm run dev
```

Frontend URL: `http://localhost:5173`

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/health` | Backend health check |
| POST | `/api/resources` | Add resource |
| GET | `/api/resources` | View all resources |
| PUT | `/api/resources/{id}` | Update resource |
| DELETE | `/api/resources/{id}` | Delete resource |
| GET | `/api/resources/high-cpu` | View high CPU resources |
| GET | `/api/resources/high-memory` | View high memory resources |
| GET | `/api/resources/total-cost` | Calculate total estimated cost |

## Monitoring Logic
Resources with CPU or memory utilization above 80% are identified as high-usage resources.

The platform calculates total estimated cost by adding the estimated cost of all registered resources.

## Current Scope and Limitations
Resource utilization metrics and estimated costs are entered as application data. The current version does not connect directly to AWS, Azure or other cloud provider APIs. Monitoring is based on stored resource values rather than live infrastructure telemetry.

## Future Enhancements
- Cloud provider integration.
- Live resource monitoring.
- Advanced anomaly detection.
- AI-assisted optimization recommendations.
- Cost and utilization reports.

## Author
**Janhavi Dilip Jagtap**

Developed as part of a technical assignment for Frigga Cloud Labs.