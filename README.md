# Full-Stack Application

A full-stack application with Java Spring Boot backend and React frontend.

## Project Structure

```
├── backend/          # Spring Boot application
├── frontend/         # React application
└── .kiro/           # Kiro configuration
```

## Getting Started

### Backend (Spring Boot)
```bash
cd backend
mvn spring-boot:run
```
The backend will run on http://localhost:8080

### Frontend (React)
```bash
cd frontend
npm install
npm start
```
The frontend will run on http://localhost:3000

## Features

- Spring Boot REST API with CORS enabled
- React frontend with Axios for API calls
- H2 in-memory database
- Proxy configuration for seamless development