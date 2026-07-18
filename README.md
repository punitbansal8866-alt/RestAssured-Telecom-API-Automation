# Telecom API Automation Capstone Project

## Project Overview

This project is an API Automation Framework developed using Java, Rest Assured, TestNG, and Maven. It automates the Telecom Contact List REST APIs and validates all major user and contact operations.

## Tech Stack

- Java 17
- Rest Assured
- TestNG
- Maven
- Eclipse IDE
- Git & GitHub

## Project Structure

```
TelecomAPIAutomation
│
├── src/test/java
│   ├── base
│   │     └── BaseTest.java
│   │
│   ├── payload
│   │     ├── UserPayload.java
│   │     ├── LoginPayload.java
│   │     └── ContactPayload.java
│   │
│   ├── tests
│   │     ├── UserTest.java
│   │     └── ContactTest.java
│   │
│   └── utils
│         ├── TokenManager.java
│         ├── UserManager.java
│         └── ContactManager.java
│
├── testng.xml
├── pom.xml
└── README.md
```

## Automated Test Scenarios

### User APIs

- Add User
- Get User Profile
- Update User
- Login User
- Logout User

### Contact APIs

- Add Contact
- Get Contact List
- Get Contact
- Update Contact (PUT)
- Partial Update Contact (PATCH)

## API Execution Flow

```
Add User
      ↓
Get User Profile
      ↓
Update User
      ↓
Login User
      ↓
Add Contact
      ↓
Get Contact List
      ↓
Get Contact
      ↓
Update Contact
      ↓
Partial Update Contact
      ↓
Logout User
```

## Test Execution

Run the TestNG suite:

```
testng.xml
```

or using Maven:

```bash
mvn clean test
```

## Features

- Data-driven user creation using dynamic email IDs
- Token-based authentication
- Reusable payload classes
- Utility classes for token and data management
- TestNG dependency management
- REST API validation using Rest Assured

## Expected Result

All automated API test cases should execute successfully.

```
Total Tests : 10
Passed      : 10
Failed      : 0
Skipped     : 0
```

## Author

**Punit Bansal**
