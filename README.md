# SWD392 - Baking Ingredients & Equipment Online Shopping System

## Project Overview

An online shopping system designed for baking ingredients and baking equipment. This repository contains the clean, initial full-stack project foundation ready to be shared with the development team.

## Technology Stack

- **Backend**: Java 17, Spring Boot 3.3.1, Maven Wrapper, Spring Data JPA, Spring Web, PostgreSQL JDBC driver, dotenv-java
- **Frontend**: React 18, Vite 8, TypeScript, React Router, Vanilla CSS
- **Database**: Supabase PostgreSQL

## Repository Structure

```
swd_assignment/
├── src/                      # Spring Boot Java source files
│   ├── main/
│   │   ├── java/com/swd392/swd_assignment/
│   │   │   ├── config/       # Web/CORS configurations
│   │   │   ├── controller/   # REST Controllers
│   │   │   ├── dto/          # Data Transfer Objects
│   │   │   ├── exception/    # Global exception handlers
│   │   │   └── SwdAssignmentApplication.java
│   │   └── resources/        # Properties files
│   └── test/                 # Test suites (unit and integration)
├── frontend/                 # React + Vite + TypeScript frontend
│   ├── src/                  # React source components and routing
│   ├── public/               # Public assets
│   ├── package.json
│   ├── .env.example
│   └── README.md
├── .env                      # Local database secrets (Git-ignored)
├── .env.example              # Local database configuration template
├── .gitignore                # Project-wide Git ignore rules
├── pom.xml                   # Maven POM configuration
├── mvnw                      # Maven wrapper script (macOS/Linux)
├── mvnw.cmd                  # Maven wrapper script (Windows)
└── README.md                 # Root documentation
```

## Prerequisites

- **Java**: JDK 17
- **Node.js**: Node 18 or above (with npm)
- **Database**: A Supabase PostgreSQL instance (or local PostgreSQL)

---

## Backend Setup

1. **Copy the environment file template**:
   ```bash
   cp .env.example .env
   ```
2. **Configure your credentials** in `.env`:
   - Paste your real database connection URL, username, and password into `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD`.
   - *Example:*
     ```env
     DB_URL=jdbc:postgresql://aws-0-ap-southeast-1.pooler.supabase.com:5432/postgres?sslmode=require
     DB_USERNAME=postgres.yourprojectref
     DB_PASSWORD=your_supabase_password
     ```
3. **Compile the backend**:
   ```bash
   ./mvnw clean compile
   ```
4. **Run the backend unit tests** (skips live database integration tests):
   ```bash
   ./mvnw test -Dgroups='!integration'
   ```

---

## Frontend Setup

1. **Navigate to the frontend directory**:
   ```bash
   cd frontend
   ```
2. **Install Node modules**:
   ```bash
   npm install
   ```
3. **Set up local environment file**:
   ```bash
   cp .env.example .env
   ```
   *Make sure `VITE_API_BASE_URL` points to your running backend (`http://localhost:8080/api`).*

---

## How to Run Both Applications

### Start the Backend
From the root directory:
```bash
./mvnw spring-boot:run
```
The backend server runs at: [http://localhost:8080](http://localhost:8080)

### Start the Frontend
From the `frontend` directory:
```bash
npm run dev
```
The frontend application runs at: [http://localhost:5173](http://localhost:5173)

---

## Available Initial Endpoints

- `GET /api/health` - Check if the Spring Boot application is alive.
- `GET /api/health/database` - Verify the connection to Supabase PostgreSQL.
- `GET /api/public/project-info` - Non-sensitive project metadata for integration tests.

---

## Git Workflow for Team Members

To keep the repository clean and secure, please follow these guidelines:

1. **Branch Protection**:
   - `main` branch contains stable, integrated, production-ready code. Never commit directly to `main`.
   - `develop` branch is used for team-wide feature integration.
2. **Feature Development**:
   - Create a feature branch from `develop` before starting work:
     ```bash
     git checkout develop
     git pull
     git checkout -b feature/short-description
     ```
3. **Pull Requests**:
   - Push your feature branch and open a Pull Request (PR) to merge into `develop`.
   - Ensure the PR builds cleanly and passes unit tests before requesting review.
4. **Security Warnings**:
   - **DO NOT commit `.env` or secret configuration files**.
   - Always verify files using `git status` before committing.
   - Example template files (`.env.example`) are trackable and contain placeholder values only.

---

## Current Implementation Status

- [x] Initial Java Spring Boot skeleton with Maven Wrapper.
- [x] Environment variable configuration with automatic local `.env` loading.
- [x] Spring Data JPA PostgreSQL connection (tested successfully with Supabase).
- [x] Centralized CORS rules enabling frontend-backend communication.
- [x] Global exception handling structure returning consistent JSON error formats.
- [x] React 18, Vite, and TypeScript frontend skeleton.
- [x] Client-side React Router routing.
- [x] Warm bakery CSS design system.
- [x] Backend and Database health status badges on Home Page.
