<div align="center">

# 🏨 Hostel Room & Student Management API

### *A Scalable, Layered Spring Boot RESTful Backend for Modern Hostel Operations*

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java" />
  <img src="https://img.shields.io/badge/Spring_Boot-3.3.5-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white" alt="Spring Boot" />
  <img src="https://img.shields.io/badge/Spring_Data_JPA-Hibernate-59666C?style=for-the-badge&logo=hibernate&logoColor=white" alt="Hibernate" />
  <img src="https://img.shields.io/badge/MySQL-Database-4479A1?style=for-the-badge&logo=mysql&logoColor=white" alt="MySQL" />
  <img src="https://img.shields.io/badge/Maven-Build_Tool-C71A36?style=for-the-badge&logo=apache-maven&logoColor=white" alt="Maven" />
  <img src="https://img.shields.io/badge/Postman-API_Testing-FF6C37?style=for-the-badge&logo=postman&logoColor=white" alt="Postman" />
</p>

<p align="center">
  <a href="#-about-the-project">About</a> •
  <a href="#-key-features">Features</a> •
  <a href="#-architecture--design">Architecture</a> •
  <a href="#-getting-started">Getting Started</a> •
  <a href="#-api-documentation">API Docs</a> •
  <a href="#-roadmap">Roadmap</a> •
  <a href="#-author">Author</a>
</p>

</div>

---

## 📖 About The Project

The **Hostel Room & Student Management API** is a backend service built with **Spring Boot** designed to streamline hostel administration. Instead of relying on manual spreadsheets or disconnected records, this API provides a centralized, consistent, and extensible RESTful interface to manage both **hostel rooms** and **student allocations**—mapped relationally via a `room_id` foreign key.

Designed with **clean code principles** and a **strict layered architecture**, the project separates HTTP handling, business logic, data transfer objects (DTOs), persistence, and error handling—making it an ideal foundation for a full-stack hostel management platform or a portfolio-grade Spring Boot microservice.

---

## ✨ Key Features

- **🔄 Complete CRUD Lifecycles** — Create, retrieve (paginated list or by ID), update, and delete both **Rooms** (`/api/rooms`) and **Students** (`/api/students`).
- **🔗 Relational Entity Mapping (`@ManyToOne`)** — Maps `Student` records to `Room` records using the `room_id` foreign key (`@JoinColumn(name = "room_id")`).
- **📄 Pagination & Sorting** — Built-in `page`, `size`, `sortBy`, and `sortDir` query parameters on `GET /api/rooms` and `GET /api/students`.
- **🧱 Strict Layered Architecture** — Clean separation of concerns across `Controller`, `Service` (Interface + Implementation), `Repository`, `Entity`, and `DTO` layers.
- **📦 Decoupled DTO Pattern** — Dedicated request (`RoomRequestDTO`, `StudentRequestDTO`) and response (`RoomResponseDTO`, `RoomResponseDTOA`, `StudentResponseDTO`) objects prevent leaking internal JPA entities directly to API consumers.
- **✅ Input Validation** — Jakarta Bean Validation (`@Valid`, `@NotBlank`, `@NotNull`, `@Email`, `@Pattern`, `@Min`) protects incoming payloads.
- **📬 Standardized API Envelope** — Unified response structure powered by `ApiResponse.java` ensures predictable JSON responses for frontend clients.
- **🛡️ Centralized Global Exception Handling** — Graceful error interception and consistent error payloads managed in `GlobalExceptionHandle.java`.
- **🗄️ Relational Persistence** — Powered by Spring Data JPA and Hibernate for seamless ORM mapping with MySQL.
- **🔌 Ready for Integration** — Easily consumable by React, Angular, Vue, Flutter, or mobile clients.

---

## 🛠️ Tech Stack

| Layer | Technology | Purpose |
| :--- | :--- | :--- |
| **Language** | Java 21 | Core backend programming language |
| **Framework** | Spring Boot 3.3.5 (Spring Web) | REST API development & embedded Tomcat server |
| **ORM / Data** | Spring Data JPA & Hibernate | Object-relational mapping, pagination & repository abstraction |
| **Validation** | Jakarta Bean Validation | Request & entity field validation |
| **Database** | MySQL | Relational database for persistent room & student storage |
| **Build Tool** | Apache Maven | Dependency management, compilation & packaging |
| **API Testing** | Postman / cURL | Endpoint verification & payload debugging |

---

## 🏗️ Architecture & Design

This project follows the **Controller → Service → Repository** pattern to ensure maintainability, testability, and loose coupling:

```text
+-------------------------------------------------------------------+
|                        Client / Postman                           |
|                   (HTTP JSON Request / Response)                  |
+-------------------------------------------------------------------+
                                  |
                                  v
+-------------------------------------------------------------------+
|                 RoomController  |  StudentController              |
|        Exposes REST endpoints & validates incoming DTOs           |
+-------------------------------------------------------------------+
                                  |
                                  v
+-------------------------------------------------------------------+
|   RoomServiceI <-- RoomService  |  StudentServiceI <-- StudentService
|          Business logic, DTO-to-Entity mapping & rules            |
+-------------------------------------------------------------------+
                                  |
                                  v
+-------------------------------------------------------------------+
|                 RoomRepository  |  StudentRepository              |
|             Spring Data JPA CRUD & Database Queries               |
+-------------------------------------------------------------------+
                                  |
                                  v
+-------------------------------------------------------------------+
|                         MySQL Database                            |
|            rooms (id)  <---  students (id, room_id FK)            |
+-------------------------------------------------------------------+
```

> **Cross-Cutting Concerns:**
> - `ApiResponse.java` wraps responses in a consistent format.
> - `GlobalExceptionHandle.java` intercepts exceptions across all controllers and returns structured error responses.

---

## 📂 Project Structure

```text
room-management/
├── pom.xml                                  # Maven configuration & dependencies
├── README.md                                # Project documentation
└── src/
    └── main/
        ├── java/
        │   └── com/
        │       └── example/
        │           └── hostel/
        │               ├── HostelApplication.java          # Spring Boot main entry point
        │               ├── apiresponse/
        │               │   └── ApiResponse.java            # Standardized API response wrapper
        │               ├── controller/
        │               │   ├── RoomController.java         # REST Controller for /api/rooms
        │               │   └── StudentController.java      # REST Controller for /api/students
        │               ├── dto/
        │               │   ├── RoomRequestDTO.java         # Incoming payload for room create
        │               │   ├── RoomResponseDTO.java        # Primary outgoing room response DTO
        │               │   ├── RoomResponseDTOA.java       # Alternative outgoing room response DTO
        │               │   ├── StudentRequestDTO.java      # Incoming payload for student create
        │               │   └── StudentResponseDTO.java     # Outgoing student response DTO (with roomId)
        │               ├── entity/
        │               │   ├── Room.java                   # JPA Entity representing rooms table
        │               │   └── Student.java                # JPA Entity representing students table (FK: room_id)
        │               ├── exception/
        │               │   └── GlobalExceptionHandle.java  # Centralized @RestControllerAdvice
        │               ├── repository/
        │               │   ├── RoomRepository.java         # JpaRepository interface for Room
        │               │   └── StudentRepository.java      # JpaRepository interface for Student
        │               └── service/
        │                   ├── sinterface/
        │                   │   ├── RoomServiceI.java       # Room service contract
        │                   │   └── StudentServiceI.java    # Student service contract
        │                   └── sclass/
        │                       ├── RoomService.java        # Room service implementation
        │                       └── StudentService.java     # Student service implementation (Room lookup)
        └── resources/
            └── application.properties                      # Database, JPA & server configuration
```

---

## 🚀 Getting Started

Follow these steps to get a local copy of the project up and running on your machine.

### Prerequisites

Ensure you have the following installed:
- **Java Development Kit (JDK)** 21 — `java -version`
- **Apache Maven** 3.8+ — `mvn -version`
- **MySQL Server** 8.0+ running locally
- **Git** (for cloning)
- **Postman** or **cURL** (for testing endpoints)

### 1. Clone the Repository

```bash
git clone https://github.com/buttagiri/room-management.git
cd room-management
```

### 2. Create the MySQL Database

Log in to your MySQL console and create the database:

```sql
CREATE DATABASE hostel_db;
```

### 3. Configure `application.properties` / `.env`

Open `src/main/resources/application.properties` (or set values in a `.env` file at the project root) and configure your database connection:

```properties
# Server Configuration
server.port=8080

# MySQL Datasource Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/hostel_db?useSSL=false&serverTimezone=UTC
spring.datasource.username=your_mysql_username
spring.datasource.password=your_mysql_password

# JPA / Hibernate Configuration
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

### 4. Build & Run the Application

```bash
# Clean and build the project
mvn clean install

# Run the Spring Boot application
mvn spring-boot:run
```

Once started, the API will be accessible at:
```text
http://localhost:8080
```

---

## 📡 API Documentation

### 1. Room API (`/api/rooms`)

| HTTP Method | Endpoint | Description | Request Body |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/rooms` | Create a new hostel room | `RoomRequestDTO` |
| `GET` | `/api/rooms` | Retrieve paginated & sorted hostel rooms (`page`, `size`, `sortBy`, `sortDir`) | *None* |
| `GET` | `/api/rooms/{id}` | Retrieve a single room by its ID | *None* |
| `PUT` | `/api/rooms/{id}` | Update details of an existing room | `Room` |
| `DELETE` | `/api/rooms/{id}` | Delete a room record by its ID | *None* |

#### Example: Create a Room (`POST /api/rooms`)

**Request Body:**
```json
{
  "roomNumber": "101",
  "roomType": "Single",
  "capacity": 2
}
```

**Sample Response (`201 Created`):**
```json
{
  "status": true,
  "message": "Room Created Successfully",
  "data": {
    "id": 1,
    "roomNumber": "101"
  }
}
```

---

### 2. Student API (`/api/students`)

| HTTP Method | Endpoint | Description | Request Body |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/students` | Create a new student and optionally map to a room via `roomId` | `StudentRequestDTO` |
| `GET` | `/api/students` | Retrieve paginated & sorted students (`page`, `size`, `sortBy`, `sortDir`) | *None* |
| `GET` | `/api/students/{id}` | Retrieve a single student by ID (includes mapped `roomId`) | *None* |
| `PUT` | `/api/students/{id}` | Update student details and/or assigned room | `Student` |
| `DELETE` | `/api/students/{id}` | Delete a student record by ID | *None* |

#### Example: Create a Student (`POST /api/students`)

> **Note:** Create a Room first via `POST /api/rooms` and pass its `id` as `roomId` (or omit `roomId` if not yet assigned).

**Request Body:**
```json
{
  "name": "Arun",
  "email": "arun@example.com",
  "number": "9876543210",
  "address": "Chennai",
  "roomId": 1
}
```

**Sample Response (`201 Created`):**
```json
{
  "status": true,
  "message": "Student Created Successfully",
  "data": {
    "id": 1,
    "name": "Arun",
    "roomId": 1
  }
}
```

#### Example: Paginated GET Request

```bash
curl -X GET "http://localhost:8080/api/students?page=0&size=10&sortBy=id&sortDir=asc"
```

---

## 🛡️ Error Handling

All unhandled exceptions and custom business errors are intercepted by `GlobalExceptionHandle.java`. Instead of returning raw stack traces, the API responds with clean, structured HTTP error responses so clients can handle failures gracefully.

Common HTTP status codes returned:
- `200 OK` — Request succeeded.
- `201 Created` — Resource created successfully.
- `400 Bad Request` — Invalid input or malformed JSON payload.
- `404 Not Found` — Requested room or student ID does not exist.
- `500 Internal Server Error` — Unexpected server-side error.

---

## 🔧 Troubleshooting

| Issue | Possible Cause | Solution |
| :--- | :--- | :--- |
| `Access denied for user` | Incorrect MySQL username/password | Verify credentials in `application.properties` or `.env`. |
| `Unknown database` | Database not created yet | Run `CREATE DATABASE hostel_db;` in MySQL. |
| `Room not found with id: X` | Passed a `roomId` that doesn't exist | Create the room first with `POST /api/rooms`. |
| `Port 8080 already in use` | Another process is using port 8080 | Change `server.port=8081` in `application.properties` or stop the conflicting process. |
| `mvn: command not found` | Maven not installed or not in `PATH` | Install Maven or use the included wrapper / IDE runner. |

---

## 🧹 Recommended `.gitignore`

To keep your GitHub repository clean, ensure you do **not** commit compiled artifacts from the `target/` folder or local secrets:

```gitignore
# Maven build output
target/
*.class
*.jar
*.war

# Environment variables
.env

# Logs
*.log

# IDE files
.idea/
*.iml
.vscode/
.settings/
.classpath
.project

# OS files
.DS_Store
Thumbs.db
```

---

## 🗺️ Roadmap

- [x] Implement **Jakarta Bean Validation** (`@Valid`, `@NotBlank`, `@Min`, `@Email`, `@Pattern`).
- [x] Add **Student / Tenant Allocation** module linked to rooms (`@ManyToOne` via `room_id`).
- [x] Implement **Pagination & Sorting** for `GET /api/rooms` and `GET /api/students`.
- [ ] Add **Spring Security + JWT** authentication & role-based access (Admin / Warden / Student).
- [ ] Add **Swagger / OpenAPI 3** interactive documentation (`springdoc-openapi`).
- [ ] Write **Unit & Integration Tests** using JUnit 5, Mockito, and MockMvc.
- [ ] Add **Dockerfile** & `docker-compose.yml` for one-command deployment with MySQL.

---

## 🤝 Contributing

Contributions are always welcome! If you'd like to improve this project:

1. Fork the repository.
2. Create a new feature branch (`git checkout -b feature/your-feature-name`).
3. Commit your changes (`git commit -m "feat: add your feature description"`).
4. Push to your branch (`git push origin feature/your-feature-name`).
5. Open a **Pull Request**.

---

## 👤 Author

**Giri C V**  
- GitHub: [@buttagiri](https://github.com/buttagiri)

---

<div align="center">

If you found this project helpful, please consider giving it a **⭐ Star** on GitHub!

</div>