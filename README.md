# CalcX – Digital Calculator

CalcX is a Java-based Digital Calculator application
developed using Spring Boot.

It provides REST APIs for mathematical calculations
and a user-friendly frontend to perform different
mathematical operations.

The application supports 27 mathematical operations
and is containerized using Docker.

# Features

- Basic arithmetic operations (Addition, Subtraction, Multiplication, Division).
- Advanced mathematical calculations (Power, Square Root, Factorial, Percentage).
- Number theory operations (Prime Number, GCD, LCM).
- Special number checks (Armstrong, Palindrome, Perfect Number, Strong Number, Harshad Number, Automorphic Number, Neon Number).
- Permutation and Combination calculations.
- GST and Discount calculations.
- RESTful API architecture using Spring Boot.
- Interactive frontend integrated with the backend.
- Docker containerization for easy deployment.

# Technology Stack

### Backend
 - Java 21 (compiler target; developed using JDK 26)
 - Spring Boot
 - Spring Web(REST APIs)
 - Maven

### Frontend

 - HTML5
 - CSS3
 - JavaScript

### DevOps & Tools
 
 - Docker 
 - IntelliJ IDEA
 - Postman
 - Git & GitHub
## Run with Docker

### Step 1: Build the project

```bash
mvn clean package -DskipTests
```

### Step 2: Build the Docker image

```bash
docker build -t calculator-image .
```

### Step 3: Run the Docker container

```bash
docker run -d --name calculator-container -p 8080:8080 calculator-image
```

### Step 4: Access the application

Frontend:
http://localhost:8080/

Swagger UI:
http://localhost:8080/swagger-ui/index.html

### Step 5: Check the running container

```bash
docker ps
```

### Stop the container

```bash
docker stop calculator-container
```

### Remove the container

```bash
docker rm calculator-container
```
## REST API Endpoints

Base URL: `http://localhost:8080/calculator`

| Method | Endpoint | Description |
|---|---|---|
| GET | `/sum` | Addition |
| GET | `/subtract` | Subtraction |
| GET | `/multiply` | Multiplication |
| GET | `/divide` | Division |
| GET | `/modulo` | Modulo |
| GET | `/power` | Power |
| GET | `/squareRoot` | Square Root |
| GET | `/percentage` | Percentage |
| GET | `/factorial` | Factorial |
| GET | `/absValue` | Absolute Value |
| GET | `/cubeRoot` | Cube Root |
| GET | `/square` | Square |
| GET | `/permutation` | Permutation |
| GET | `/combination` | Combination |
| GET | `/discount` | Discount |
| GET | `/gst` | GST |
| GET | `/prime` | Prime Number Check |
| GET | `/gcd` | Greatest Common Divisor |
| GET | `/lcm` | Least Common Multiple |
| GET | `/fibonacci` | Fibonacci Series |
| GET | `/armstrong` | Armstrong Number Check |
| GET | `/palindrome` | Palindrome Check |
| GET | `/perfectNumber` | Perfect Number Check |
| GET | `/strongNumber` | Strong Number Check |
| GET | `/hashedNumber` | Harshad Number Check |
| GET | `/automorphicNumber` | Automorphic Number Check |
| GET | `/neonNumber` | Neon Number Check |

### Example API Request

```http
GET http://localhost:8080/calculator/sum?a=10&b=20
```

Expected Response:

```text
30
```
## Screenshots

### Calculator Homepage
![CalcX Calculator Homepage](screenshots/calculator-home.png)

### Calculation Result
![CalcX Calculation Result](screenshots/calculator-result.png)
