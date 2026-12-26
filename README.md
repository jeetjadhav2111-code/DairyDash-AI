# DairyDash AI

**AI-Powered Dairy Management & E-Commerce Platform**

DairyDash AI is an enterprise-oriented dairy management and e-commerce platform designed to simplify dairy business operations. It aims to connect dairy suppliers, administrators, and customers through a centralized digital platform.

## Technologies Used

### Backend
- Java 21
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate ORM
- Maven
- RESTful APIs

### Database
- MySQL

### Tools
- IntelliJ IDEA / Eclipse
- Visual Studio Code
- Postman
- Git & GitHub

## Current Features

- **Category Management:** Create, retrieve, and manage product categories.
- **Product Management:** Manage dairy products, prices, SKUs, and product details.
- **Supplier Management:** Manage supplier information and records.
- **REST API Development:** Expose backend functionality through REST endpoints.
- **Exception Handling:** Centralized exception handling using `@RestControllerAdvice`.
- **Input Validation:** Validate incoming API requests.
- **Spring Security:** Configure API access and security.

## Planned Features

- Inventory Management
- Stock Unit Management
- Customer Management
- Order Management
- Payment Management
- AI-Based Recommendations
- Microservices Architecture
- Dashboard and Analytics

## Project Architecture

The backend follows a layered architecture:

```text
Client (Postman / Frontend)
          |
          v
     Controller
          |
          v
       Service
          |
          v
     Repository
          |
          v
       MySQL
```

## Getting Started

### Prerequisites

- Java 21 or later
- MySQL
- Maven
- Git

### Installation

1. Clone the repository:

```bash
git clone https://github.com/jeetjadhav2111-code/DairyDash-AI.git
```

2. Open the backend project:

```bash
cd DairyDash-AI/backend/dairydash-ai
```

3. Configure your MySQL database in `application.properties`.

4. Build the project:

```bash
mvn clean install
```

5. Run the application:

```bash
mvn spring-boot:run
```

The application runs on:

```text
http://localhost:8080
```

## API Testing

Use Postman to test the REST APIs.

Base URL:

```text
http://localhost:8080/api/v1
```

## Developer

**Ajay Jadhav**

B.Sc. Computer Science | Java Full Stack Developer

GitHub: [jeetjadhav2111-code](https://github.com/jeetjadhav2111-code)

---

*DairyDash AI – Modernizing Dairy Business Management Through Technology.*
