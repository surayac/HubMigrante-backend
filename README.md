# HUBMigrante – Backend API

The **HubMigrante** Backend is a secure, scalable REST API built with **Spring Boot 3, Java 21, and PostgreSQL**, designed to support the HubMigrante platform — an application that helps users simulate visa options and plan their immigration process with clarity and confidence.

The API manages authentication, user profiles, visa simulations, and data persistence, providing a robust foundation for the HubMigrante Frontend.

---


## ⚙️ Technologies & Tools

| Category | Technologies |
|------------|-------------|
| **Language** | Java 21 |
| **Framework** | Spring Boot 3 |
| **Security** | Spring Security + JWT |
| **Database** | PostgreSQL |
| **Validation** | Jakarta Validation |
| **Architecture** |  MVC + DTO + Mapper pattern |
| **Testing** | JUnit 5 + Mockito |

---

## 🧭 Project Architecture

The project follows a clean MVC layered architecture with DTOs and Mappers:

DTOs for secure and structured communication

Mappers to separate domain models from API representations

Services handling business logic (visa logic, user operations)

GlobalExceptionHandler ensuring consistent API errors

## 🧩 Folder Structure

```bash
HubMigrante-Backend
│
├── src/main/java/com/project/HubMigrante
│   ├── controller/
│   │   ├── UserController.java
│   │   └── SimulationController.java
│   │
│   ├── dto/
│   │   ├── request/
│   │   │   ├── SimulationRequestDTO.java
│   │   |   ├── UserRequestDTO.java
│   │   |   └── UserUpdateDTO.java
│   │   ├── response/
│   │   │   ├── SimulationResponseDTO.java
│   │   |   └── UserResponseDTO.java
│   │
│   ├── entity/
│   │   ├── User.java
│   │   ├── Simulation.java
│   │   └── Visa.java
│   │
│   ├── exception/
│   │   └── GlobalExceptionHandler.java
|   |
│   ├── mapper/
│   │   ├── SimulationMapper.java
│   │   └── UserMapper.java
│   │ 
│   ├── repository/
│   │   ├── SimulationRepository.java
│   │   ├── UserRepository.java
│   │   └── VisaRepository.java
│   │
│   ├── security/
│   │   ├── filter/
│   │   │   ├── JWTAuthentication.java
│   │   |   └── JWTAuthorization.java
│   │   ├── CustomAuthenticationManager.java
│   │   ├── CustomUserDetailsService.java
│   │   ├── SpringConfig.java
│   │   └── UserDetail.java
│   ├── seeder/
│   │   └── DatabaseSeeder.java
│   │
│   ├── service/
│   │   ├── simulation/
│   │       ├── SimulationService.java
│   │       └── SimulationServiceImpl.java
│   │   ├── user/
│   │   │   ├── UserService.java
│   │   │   └── UserServiceImpl.java
│   │   └── visa/
│   │       ├── VisaService.java
│   │       └── VisaServiceImpl.java
│   │
│   └── HubMigranteApplication.java
│
├── src/main/resources/
│   ├── application.properties
│
├── src/test/java/com/project/HubMigrante
│   ├── controller/
│   │   ├── SimulationControllerTest.java
│   │   └── UserControllerTest.java
│   │
│   ├── service/
│   │   ├── SimulationServiceImplTest.java
│   │   └── UserServiceImplTest.java
│
└── pom.xml

```
---

## 🚀 Running the Project

### 🧱 Requirements
- JDK 21
- PostgreSQL running locally
- Maven is not needed: the project ships with the Maven wrapper (`mvnw` / `mvnw.cmd`)

### 1. Clone and create the database
```bash
git clone https://github.com/surayac/HubMigrante-backend.git
cd HubMigrante-backend
createdb -U postgres hubmigrante   # or create it from pgAdmin
```

### 2. Configure the environment
Copy `.env.example` to `.env` and fill it in. The `.env` file is ignored by git and loaded automatically on startup.

```bash
cp .env.example .env              # Windows: Copy-Item .env.example .env
```

| Variable | Required | Description |
|----------|----------|-------------|
| `DB_URL` | Yes | JDBC URL of the database, e.g. `jdbc:postgresql://localhost:5432/hubmigrante` |
| `DB_USERNAME` | Yes | Database user |
| `DB_PASSWORD` | Yes | Database password |
| `JWT_SECRET` | Yes | Key used to sign login tokens. At least 64 characters; the app refuses to start otherwise |
| `ALLOWED_ORIGINS` | No | Comma-separated frontend URLs allowed to call the API. Defaults to `http://localhost:5173` |

Generate a `JWT_SECRET` with:

```bash
openssl rand -base64 64 | tr -d '\n'
```

On Windows PowerShell:

```powershell
$b = New-Object byte[] 64; [Security.Cryptography.RandomNumberGenerator]::Create().GetBytes($b); [Convert]::ToBase64String($b)
```

### 3. Start the backend
```bash
./mvnw spring-boot:run            # Windows: .\mvnw.cmd spring-boot:run
```

The API runs at 👉 http://localhost:8080. On first start the tables are created and the visa types are seeded.

### 🧪 Running the tests
```bash
./mvnw test                       # Windows: .\mvnw.cmd test
```

`HubMigranteBackendApplicationTests` starts the whole application, so it needs the database and `.env` from the steps above. Every pull request runs the full suite on GitHub Actions against a Postgres container.

## 👩‍💻 Contact me

**Suraya Mattar** | [LinkedIn](https://www.linkedin.com/in/suraya-mattar/) | [GitHub](https://github.com/surayac) |
