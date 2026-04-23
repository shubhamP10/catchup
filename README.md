# Catchup App Backend

A technology-enabled luxury service backend built with Spring Boot. This API facilitates real-time location tracking and meetup coordination between friends.

## 🚀 Tech Stack

* **Java 21** (Optimized for M-series Mac performance)
* **Spring Boot 3.x** (Data JPA, Web, Validation)
* **MySQL 9.x** (Running via Docker)
* **Gradle** (Build automation)
* **Lombok** (Boilerplate reduction)

## 🛠️ Project Structure

The project follows a modular Layered Architecture:
* `controller/`: REST API endpoints.
* `service/`: Business logic interfaces and `impl/` implementations.
* `domain/`: Database entities (User, Meetup, Participant).
* `repository/`: Spring Data JPA interfaces.
* `dto/`: Data Transfer Objects for clean API contracts.

## ⚙️ Prerequisites

* Docker Desktop installed on macOS.
* Java 21 JDK.
* IntelliJ IDEA (Ultimate recommended).

## 🏃 Getting Started

### 1. Database Setup (Docker)
Ensure your MySQL container is running. If not, use the following command:

```bash
docker run --name catchup-mysql \
  -e MYSQL_ROOT_PASSWORD=root \
  -e MYSQL_DATABASE=catchup_db \
  -p 3306:3306 -d mysql:latest
