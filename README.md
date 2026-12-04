# Contact Management System

Cohort 10 — Java Fullstack (Spring Boot + ReactJS) assignment for **Muhammad Nouman Rana**.

## Project Structure

```text
cohort-10-java-21436-nouman/
├── .coderabbit.yaml          # Automated PR review configuration
├── .gitignore                # Root git ignore rules
├── README.md                 # Project overview and setup instructions
├── backend/                  # Spring Boot (Java 21, Maven) REST API
│   ├── database/             # Planned: SQL Server schema scripts (PR #2)
│   ├── mvnw / mvnw.cmd       # Maven Wrapper scripts
│   ├── pom.xml               # Backend dependencies and build configuration
│   └── src/
│       ├── main/java/com/tenpearls/contactmanagement/
│       │   ├── BackendApplication.java
│       │   ├── auth/         # Authentication & JWT (PR #3-#4)
│       │   ├── common/       # Shared exceptions & API responses (PR #3)
│       │   ├── config/       # Security, CORS, and app configuration (PR #3)
│       │   ├── contact/      # Contact CRUD, search & pagination (PR #2, #5)
│       │   └── user/         # User entity, profile & password management (PR #2, #4)
│       ├── main/resources/
│       │   ├── application.yml
│       │   └── logback-spring.xml
│       └── test/
│           ├── java/com/tenpearls/contactmanagement/
│           │   └── BackendApplicationTests.java
│           └── resources/
│               └── application.yml
└── frontend/                 # React.js (Vite) Single Page Application
    ├── index.html
    ├── package.json
    ├── vite.config.js
    └── src/
        ├── api/              # Planned: Axios client & API service functions (PR #6-#7)
        ├── components/       # Planned: Reusable UI components & modals (PR #6-#7)
        ├── context/          # Planned: React Context providers (AuthContext) (PR #6)
        ├── pages/            # Planned: Application screens (Login, Register, Contacts, Profile) (PR #6-#7)
        └── utils/            # Planned: Validation and formatting helpers (PR #6-#7)
```

## Technology Stack

- **Backend:** Java 21, Spring Boot 4, Spring Data JPA (Hibernate), Spring Security, SLF4J / Logback, JUnit 5 & Mockito
- **Database:** SQL Server (`sqlserver` profile), H2 in-memory (`dev` & tests)
- **Frontend:** React 19, Vite
- **Quality & Tooling:** SonarQube, CodeRabbit, Git

## Running Locally

### Backend
```powershell
cd backend
.\mvnw.cmd spring-boot:run
```
By default, the `dev` profile runs with an in-memory H2 database (`http://localhost:8080`, H2 console at `/h2-console`).  
To run tests:
```powershell
cd backend
.\mvnw.cmd clean test
```

### Frontend
From the repository root (if you are still inside `backend/`, run `cd ..` first):
```powershell
cd frontend
npm install
npm run dev
```
