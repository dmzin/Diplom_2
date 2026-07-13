# API Test Automation — Stellar Burgers

[![Java 11](https://img.shields.io/badge/Java-11-ED8B00?logo=openjdk&logoColor=white)](https://adoptium.net/)
[![JUnit 4](https://img.shields.io/badge/JUnit-4.13.2-25A162?logo=junit5&logoColor=white)](https://junit.org/junit4/)
[![REST Assured](https://img.shields.io/badge/REST%20Assured-5.3.1-64BC4B?style=flat-square)](https://rest-assured.io/)
[![Allure](https://img.shields.io/badge/Allure-2.21.0-EB4D4D?style=flat-square)](https://docs.qameta.io/allure-report/)
[![Jackson](https://img.shields.io/badge/Jackson-2.15.2-000000?style=flat-square)](https://github.com/FasterXML/jackson)
[![Lombok](https://img.shields.io/badge/Lombok-1.18.28-FF6F00?style=flat-square)](https://projectlombok.org/)
[![JavaFaker](https://img.shields.io/badge/JavaFaker-1.0.2-FF9800?style=flat-square)](https://github.com/DiUS/java-faker)
[![Maven](https://img.shields.io/badge/Maven-3-C71A36?style=flat-square&logo=apache-maven)](https://maven.apache.org)

Automated REST API test suite for **Stellar Burgers** — an online burger ordering service. The project validates the core backend functionality responsible for user registration, authentication, and order creation, covering both positive scenarios and error handling.

Built with **REST Assured** and **JUnit 4**, the project follows a layered architecture based on the **Step Pattern**, **Factory Pattern**, and **POJO models**. Test data is generated dynamically using **JavaFaker**, API operations are encapsulated in reusable step classes, and **Allure** provides detailed execution reports with step-level logging. Every test is fully isolated and performs automatic cleanup of created resources.

---

# Tech Stack

| Layer | Technology |
|---|---|
| **Language** | Java 11 |
| **Test Runner** | JUnit 4.13.2 |
| **API Testing** | REST Assured 5.3.1 |
| **Reporting** | Allure 2.21.0 |
| **Serialization** | Jackson Databind |
| **Data Generation** | JavaFaker |
| **Models** | Lombok |
| **Assertions** | Hamcrest |
| **Build Tool** | Apache Maven |

---

# Project Architecture

The project follows a layered architecture that separates data generation, request execution and test logic.

```
src/
├── main/java/
│
├── data/
│   ├── Constants.java
│   ├── UserData.java
│   └── OrderData.java
│
├── model/
│   ├── User.java
│   ├── UserCredentials.java
│   └── Order.java
│
├── steps/
│   ├── UserSteps.java
│   └── OrderSteps.java
│
└── test/java/
    ├── CreateUserTest.java
    ├── LoginUserTest.java
    └── CreateOrderTest.java
```

### Key Design Decisions

- **Step Pattern** — reusable API wrappers encapsulate REST Assured requests and Allure `@Step` annotations.
- **Factory Pattern** — dedicated factory classes generate valid, invalid and randomized test data.
- **POJO Models** — request and response bodies are represented as strongly typed Java objects.
- **Dynamic Test Data** — JavaFaker guarantees unique users for every execution.
- **Automatic Cleanup** — created users are removed after every test to ensure independence.
- **Centralized Configuration** — API endpoints and shared constants are stored in a single configuration class.

---

# Implemented Test Scenarios

### User Registration

| Scenario | Expected Result |
|---|---|
| Create unique user | 200 + `success=true` |
| Create duplicate user | 403 |
| Missing email | 403 |
| Missing password | 403 |
| Missing name | 403 |

### User Authentication

| Scenario | Expected Result |
|---|---|
| Valid credentials | 200 |
| Wrong email | 401 |
| Wrong password | 401 |
| Non-existent user | 401 |

### Order Creation

| Scenario | Expected Result |
|---|---|
| Authorized user | 200 |
| Unauthorized user | 200 |
| Missing ingredients | 400 |
| Invalid ingredient hash | 500 |

---

# Features

- ✅ Step Pattern for reusable API operations
- ✅ Factory Pattern for generating randomized test data
- ✅ Strongly typed POJO request models
- ✅ JavaFaker-generated unique users
- ✅ Automatic resource cleanup after every test
- ✅ Validation of both HTTP status codes and response bodies
- ✅ Allure step annotations for readable reports
- ✅ Jackson serialization/deserialization
- ✅ Centralized configuration of endpoints
- ✅ Independent and repeatable test execution

---

# Running the Project

```bash
# Run all tests
mvn clean test

# Generate Allure report
mvn allure:report

# Open Allure report
mvn allure:serve

# Run a single test class
mvn test -Dtest=CreateUserTest
```

Allure results are generated in:

```
target/allure-results/
```

---

# What This Project Demonstrates

- REST API automation with REST Assured
- Layered test architecture
- Step Pattern
- Factory Pattern
- POJO-based request modeling
- Randomized data generation
- Independent API testing
- JSON serialization with Jackson
- Rich Allure reporting
- Maven build automation

---

# Notes

- Ingredient identifiers are requested dynamically before executing order tests, ensuring valid request payloads.
- User accounts created during testing are removed automatically during teardown.
- One negative test intentionally verifies the application's current behaviour when invalid ingredient hashes are submitted. The API responds with **500 Internal Server Error**, highlighting an existing server-side defect.
- HTTP status codes are referenced through Apache HttpClient constants, improving readability and avoiding magic numbers.
