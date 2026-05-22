# Secure Banking Transaction System

A Spring Boot based Secure Banking Transaction System with JWT Authentication, Account Management, Transaction Processing, Audit Logs, Validation, Exception Handling, and Transaction Safety using Optimistic Locking.

---

## Features

### Authentication & Security
- User Registration
- User Login
- JWT Authentication
- Spring Security
- Password Encryption using BCrypt

### Account Management
- Create Account
- Get Accounts
- Deposit Money
- Withdraw Money

### Transactions
- Transfer Money
- Transaction History
- Transaction Integrity using `@Transactional`
- Prevent Race Conditions using Optimistic Locking (`@Version`)

### Logging & Validation
- Audit Logs
- Global Exception Handling
- Request Validation

### Testing
- Unit Testing using JUnit & Mockito

### API Documentation
- Swagger UI

---

## Tech Stack

- Java 17
- Spring Boot
- Spring Security
- JWT
- Spring Data JPA
- MySQL
- Maven
- Swagger/OpenAPI
- JUnit
- Mockito

---

## Project Structure

```text
src
│
├── config
│   ├── SecurityConfig
│   └── OpenApiConfig
│
├── controller
│   ├── AuthController
│   └── AccountController
│
├── dto
│   ├── request
│   └── response
│
├── entity
│
├── exception
│
├── repository
│
├── security
│   ├── JwtService
│   ├── JwtAuthenticationFilter
│   └── CustomUserDetailsService
│
├── service
│   └── impl
│
└── SecurebankingsystemApplication
```

---

## Database Setup

Open MySQL and create database:

```sql
CREATE DATABASE secure_banking_db;
```

---

## Configure application.yaml

Update your database configuration:

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/secure_banking_db
    username: root
    password: password

  jpa:
    hibernate:
      ddl-auto: update

    show-sql: true

server:
  port: 8080

jwt:
  secret: yourSecretKeyHereYourSecretKeyHereYourSecretKeyHere
```

---

## Run the Application

Clone repository:

```bash
git clone https://github.com/your-username/securebankingsystem.git
```

Move into project:

```bash
cd securebankingsystem
```

Build project:

```bash
mvn clean install
```

Run application:

```bash
mvn spring-boot:run
```

Application starts on:

```text
http://localhost:8080
```

---

## Swagger API Documentation

Open:

```text
http://localhost:8080/swagger-ui/index.html
```

---

## API Endpoints

### Authentication

Register

```http
POST /api/auth/register
```

Request:

```json
{
    "name":"Uday",
    "email":"uday@gmail.com",
    "password":"password123"
}
```

Login

```http
POST /api/auth/login
```

Request:

```json
{
    "email":"uday@gmail.com",
    "password":"password123"
}
```

---

### Account APIs

Create Account

```http
POST /api/accounts
```

Get Accounts

```http
GET /api/accounts
```

Deposit

```http
POST /api/accounts/deposit?accountNumber=ACC1001&amount=1000
```

Withdraw

```http
POST /api/accounts/withdraw?accountNumber=ACC1001&amount=100
```

Transfer

```http
POST /api/accounts/transfer
```

Request:

```json
{
    "fromAccount":"ACC1001",
    "toAccount":"ACC1002",
    "amount":500
}
```

Get Transactions

```http
GET /api/transactions
```

---

## Authentication Usage

Copy token from Login API response:

```text
Bearer eyJhbGciOiJIUzI1Ni...
```

Add in request headers:

```text
Authorization: Bearer <token>
```

---

## Database Schema

Tables:

- users
- accounts
- transactions
- audit_logs

Relationships:

```text
Users
   |
   | 1 : many
Accounts
   |
   | 1 : many
Transactions

AuditLogs
```

---

## Unit Testing

Run tests:

```bash
mvn test
```

---



## Author

Shanmuga Sri Udaykiran M S
