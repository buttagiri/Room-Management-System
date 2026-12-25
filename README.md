<div align="center">

# 🏨 Hostel Room Management API

### *A Scalable, Layered Spring Boot RESTful Backend for Modern Hostel Operations*

<p align="center">
  <img src="https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java" />
  <img src="https://img.shields.io/badge/Spring_Boot-3.x-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white" alt="Spring Boot" />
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

The **Hostel Room Management API** is a backend service built with **Spring Boot** designed to streamline hostel room administration. Instead of relying on manual spreadsheets or disconnected records, this API provides a centralized, consistent, and extensible RESTful interface to manage room lifecycles—from creation and retrieval to updates and deletion.

Designed with **clean code principles** and a **strict layered architecture**, the project separates HTTP handling, business logic, data transfer objects (DTOs), persistence, and error handling—making it an ideal foundation for a full-stack hostel management platform or a portfolio-grade Spring Boot microservice.

---

## ✨ Key Features

- **🔄 Complete CRUD Lifecycle** — Create, retrieve (all or by ID), update, and delete hostel rooms via intuitive REST endpoints.
- **🧱 Strict Layered Architecture** — Clean separation of concerns across `Controller`, `Service` (Interface + Implementation), `Repository`, `Entity`, and `DTO` layers.
- **📦 Decoupled DTO Pattern** — Dedicated request (`RoomRequestDTO`) and response (`RoomResponseDTO`, `RoomResponseDTOA`) objects prevent leaking internal JPA entities directly to API consumers.
- **📬 Standardized API Envelope** — Unified response structure powered by `ApiResponse.java` ensures predictable JSON responses for frontend clients.
- **🛡️ Centralized Global Exception Handling** — Graceful error interception and consistent error payloads managed in `GlobalExceptionHandle.java`.
- **🗄️ Relational Persistence** — Powered by Spring Data JPA and Hibernate for seamless ORM mapping with MySQL.
- **🔌 Ready for Integration** — Easily consumable by React, Angular, Vue, Flutter, or mobile clients.

---

## 🛠️ Tech Stack

| Layer | Technology | Purpose |
| :--- | :--- | :--- |
| **Language** | Java 17+ | Core backend programming language |
| **Framework** | Spring Boot 3.x (Spring Web) | REST API development & embedded Tomcat server |
| **ORM / Data** | Spring Data JPA & Hibernate | Object-relational mapping & repository abstraction |
| **Database** | MySQL | Relational database for persistent room storage |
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
|                        RoomController                             |
|        Exposes REST endpoints & validates incoming DTOs           |
+-------------------------------------------------------------------+
                                  |
                                  v
+-------------------------------------------------------------------+
|                 RoomServiceI  <--  RoomService                    |
|          Business logic, DTO-to-Entity mapping & rules            |
+-------------------------------------------------------------------+
                                  |
                                  v
+-------------------------------------------------------------------+
|                         RoomRepository                            |
|             Spring Data JPA CRUD & Database Queries               |
+-------------------------------------------------------------------+
                                  |
                                  v
+-------------------------------------------------------------------+
|                         MySQL Database                            |
|                       (Persistent Storage)                        |
+-------------------------------------------------------------------+
```

> **Cross-Cutting Concerns:**
> - `ApiResponse.java` wraps successful responses in a consistent format.
> - `GlobalExceptionHandle.java` intercepts runtime exceptions across all controllers and returns structured error responses.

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
        │               │   └── RoomController.java         # REST Controller exposing room APIs
        │               ├── dto/
        │               │   ├── RoomRequestDTO.java         # Incoming payload for create/update
        │               │   ├── RoomResponseDTO.java        # Primary outgoing room response DTO
        │               │   └── RoomResponseDTOA.java       # Alternative outgoing response DTO
        │               ├── entity/
        │               │   └── Room.java                   # JPA Entity representing rooms table
        │               ├── exception/
        │               │   └── GlobalExceptionHandle.java  # Centralized @RestControllerAdvice
        │               ├── repository/
        │               │   └── RoomRepository.java         # JpaRepository interface for Room
        │               └── service/
        │                   ├── sinterface/
        │                   │   └── RoomServiceI.java       # Service layer contract (interface)
        │                   └── sclass/
        │                       └── RoomService.java        # Service implementation & business logic
        └── resources/
            └── application.properties                      # Database, JPA & server configuration
```

---

## 🚀 Getting Started

Follow these steps to get a local copy of the project up and running on your machine.

### Prerequisites

Ensure you have the following installed:
- **Java Development Kit (JDK)** 17 or higher — `java -version`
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

### 3. Configure `application.properties`

Open `src/main/resources/application.properties` and configure your database connection:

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

**Base URL:** `http://localhost:8080/api/rooms`

### Endpoint Summary

| HTTP Method | Endpoint | Description | Request Body |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/rooms` | Create a new hostel room | `RoomRequestDTO` |
| `GET` | `/api/rooms` | Retrieve all hostel rooms | *None* |
| `GET` | `/api/rooms/{id}` | Retrieve a single room by its ID | *None* |
| `PUT` | `/api/rooms/{id}` | Update details of an existing room | `RoomRequestDTO` |
| `DELETE` | `/api/rooms/{id}` | Delete a room record by its ID | *None* |

---

### Example Requests & Responses

#### 1. Create a Room (`POST /api/rooms`)

**Request Body:**
```json
{
  "roomNumber": "101",
  "roomType": "Single",
  "capacity": 2
}
```

**Sample Response (`201 Created` / `200 OK`):**
```json
{
  "id": 1,
  "roomNumber": "101"
}
```

#### 2. Get All Rooms (`GET /api/rooms`)

```bash
curl -X GET http://localhost:8080/api/rooms
```

#### 3. Get Room by ID (`GET /api/rooms/1`)

```bash
curl -X GET http://localhost:8080/api/rooms/1
```

#### 4. Update a Room (`PUT /api/rooms/1`)

```bash
curl -X PUT http://localhost:8080/api/rooms/1 \
  -H "Content-Type: application/json" \
  -d '{
    "roomNumber": "101A",
    "roomType": "Double",
    "capacity": 3
  }'
```

#### 5. Delete a Room (`DELETE /api/rooms/1`)

```bash
curl -X DELETE http://localhost:8080/api/rooms/1
```

---

## 🛡️ Error Handling

All unhandled exceptions and custom business errors are intercepted by `GlobalExceptionHandle.java`. Instead of returning raw stack traces, the API responds with clean, structured HTTP error responses so clients can handle failures gracefully.

Common HTTP status codes returned:
- `200 OK` — Request succeeded.
- `201 Created` — Resource created successfully.
- `400 Bad Request` — Invalid input or malformed JSON payload.
- `404 Not Found` — Requested room ID does not exist.
- `500 Internal Server Error` — Unexpected server-side error.

---

## 🔧 Troubleshooting

| Issue | Possible Cause | Solution |
| :--- | :--- | :--- |
| `Access denied for user` | Incorrect MySQL username/password | Verify credentials in `application.properties`. |
| `Unknown database` | Database not created yet | Run `CREATE DATABASE hostel_db;` in MySQL. |
| `Port 8080 already in use` | Another process is using port 8080 | Change `server.port=8081` in `application.properties` or stop the conflicting process. |
| `mvn: command not found` | Maven not installed or not in `PATH` | Install Maven or use the included wrapper / IDE runner. |

---

## 🧹 Recommended `.gitignore`

To keep your GitHub repository clean, ensure you do **not** commit compiled artifacts from the `target/` folder or local IDE files. Add a `.gitignore` file at the root of the project:

```gitignore
# Maven build output
target/
*.class
*.jar
*.war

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

Future enhancements planned for this project:
- [ ] Add **Swagger / OpenAPI 3** interactive documentation (`springdoc-openapi`).
- [ ] Implement **Jakarta Bean Validation** (`@Valid`, `@NotBlank`, `@Min`) on `RoomRequestDTO`.
- [ ] Add **Student / Tenant Allocation** module linked to rooms.
- [ ] Implement **Pagination & Sorting** for `GET /api/rooms`.
- [ ] Add **Spring Security + JWT** authentication & role-based access (Admin / Warden / Student).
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