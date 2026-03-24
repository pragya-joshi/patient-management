# Patient Management System (Microservices)

A robust, scalable microservices-based patient management system built with Spring Boot, Docker, and Apache Kafka.

## 🏗 Architecture Overview

The system follows a distributed microservices architecture:

- **Discovery Service (Eureka)**: Centralized service registry for dynamic service discovery.
- **API Gateway**: Single entry point for all client requests, handling routing and security.
- **Microservices**:
  - `auth-service`: Manages user authentication and JWT token issuance.
  - `patient-service`: Core service for patient data management. Connects to `billing-service` via **gRPC**.
  - `billing-service`: Handles patient billing and financial records. Exposes a **gRPC** server for internal communication.
  - `analytics-service`: Consumes events from Kafka to provide data insights.
- **Infrastructure**:
  - **PostgreSQL**: Relational databases for persistent storage.
  - **Apache Kafka**: Event streaming platform for inter-service communication.
  - **Kafka UI**: Web interface for monitoring Kafka topics and messages.

## 🚀 Getting Started

### Prerequisites

- Docker and Docker Compose
- Java 21 (for local development)
- Maven (for local builds)

### Setup

1.  **Environment Variables**:
    Clone the `.env.example` to a new `.env` file and fill in your secrets.
    ```bash
    cp .env.example .env
    ```

2.  **Run the entire stack**:
    ```bash
    docker-compose up --build
    ```

## 📡 Service Map

| Service | Port (Host) | Internal URL |
|---|---|---|
| **Discovery Service** | 8761 | `http://discovery-service:8761` |
| **API Gateway** | 4004 | `http://api-gateway:4004` |
| **Auth Service** | 4005 | `http://auth-service:4005` |
| **Patient Service** | 4000 | `http://patient-service:4000` |
| **Billing Service** | 4001 / 9001 (gRPC) | `http://billing-service:4001` |
| **Analytics Service** | 4002 | `http://analytics-service:4002` |
| **Kafka UI** | 8080 | `http://localhost:8080` |

## 🛠 Tech Stack

- **Backend**: Spring Boot 3.5.11, Spring Cloud 2025.x
- **Communication**: REST (JSON), **gRPC (Protobuf)**, Apache Kafka
- **Database**: PostgreSQL (Dockerized)
- **Messaging**: Apache Kafka
- **Containerization**: Docker & Docker Compose
- **API Documentation**: SpringDoc OpenAPI (Swagger)
