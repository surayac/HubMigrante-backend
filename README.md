# HUBMigrante – Backend API

The **HubMigrante** Backend is a secure, scalable REST API built with **Spring Boot 3, Java 17, and PostgreSQL**, designed to support the HubMigrante platform — an application that helps users simulate visa options and plan their immigration process with clarity and confidence.

The API manages authentication, user profiles, visa simulations, and data persistence, providing a robust foundation for the HubMigrante Frontend.

---


## ⚙️ Technologies & Tools

| Category | Technologies |
|------------|-------------|
| **Language** | Java 17 |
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

### 🧱 Requirementss
-  JDK 17+ 
- Maven 3+
- PostgreSQL running locally
- HubMigrante Frontend (optional during API testing)

### 📌 Environment Variables (example)
```bash
spring.datasource.url=jdbc:postgresql://localhost:5432/hubmigrante
spring.datasource.username=postgres
spring.datasource.password=yourPassword
spring.jpa.hibernate.ddl-auto=update
```

### ▶️ Start the Backend
```bash
# 1. Clone repository
git clone https://github.com/YourUser/HubMigrante-Backend.git

# 2. Enter project folder
cd HubMigrante-Backend

# 3. Build
mvn clean install

# 4. Run
mvn spring-boot:run

```
Server runs at:

👉 http://localhost:8080

## 👩‍💻 Contact me

**Suraya Mattar** | [LinkedIn](https://www.linkedin.com/in/suraya-mattar/) | [GitHub](https://github.com/surayac) |
