# 📚 ExamNotes AI — Spring Boot Backend

A production-ready REST API backend for **ExamNotes AI**, an intelligent note-generation platform that helps students create structured, exam-ready notes using AI. Built with Spring Boot 4.1, secured with JWT + OAuth2, and deployed on Render.

🌐 **Live API:** [https://examnotes-ai-springboot-backend.onrender.com](https://examnotes-ai-springboot-backend.onrender.com)

---

## 🚀 Features

- 🔐 **Authentication & Authorization** — JWT-based stateless auth with Spring Security
- 🌍 **OAuth2 Social Login** — Login via Google and other OAuth2 providers
- 📧 **Email Service** — Transactional email support via Spring Mail
- 🗃️ **PostgreSQL Database** — Persistent data storage with Spring Data JPA
- ✅ **Input Validation** — Bean validation on all incoming requests
- 🐳 **Dockerized** — Multi-stage Docker build for lean, production-ready containers
- ☁️ **Deployed on Render** — Live and accessible via public URL

---

## 🛠️ Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 17 |
| Framework | Spring Boot 4.1 |
| Security | Spring Security, JWT (jjwt 0.13.0), OAuth2 |
| Database | PostgreSQL + Spring Data JPA |
| Email | Spring Boot Mail |
| Build Tool | Maven |
| Containerization | Docker (multi-stage, distroless Java 17) |
| Deployment | Render |
| Utilities | Lombok |

---

## 📁 Project Structure

```
ExamNotes-ai-SpringBoot-Backend/
├── src/
│   └── main/
│       ├── java/com/example/ExamNotesAI/
│       │   ├── controller/       # REST controllers
│       │   ├── service/          # Business logic
│       │   ├── repository/       # JPA repositories
│       │   ├── model/            # Entity classes
│       │   ├── dto/              # Request/Response DTOs
│       │   ├── security/         # JWT, OAuth2, Security config
│       │   └── config/           # App-level configuration
│       └── resources/
│           └── application.properties
├── Dockerfile
├── pom.xml
└── mvnw
```

---

## ⚙️ Getting Started

### Prerequisites

- Java 17+
- Maven 3.9+
- PostgreSQL database
- (Optional) Docker

### 1. Clone the Repository

```bash
git clone https://github.com/Divyansh1802/ExamNotes-ai-SpringBoot-Backend.git
cd ExamNotes-ai-SpringBoot-Backend
```


### 2. Run Locally

```bash
./mvnw spring-boot:run
```

The API will be available at `http://localhost:8080`.

---

## 🐳 Docker

### Build and Run

```bash
# Build the image
docker build -t examnotes-ai-backend .

# Run the container
docker run -p 8080:8080 \
  -e SPRING_DATASOURCE_URL=jdbc:postgresql://host:5432/examnotes \
  -e SPRING_DATASOURCE_USERNAME=your_user \
  -e SPRING_DATASOURCE_PASSWORD=your_password \
  examnotes-ai-backend
```

The Dockerfile uses a **multi-stage build** — Maven compiles the JAR in the build stage, and the final image is based on a minimal distroless Java 17 runtime for a smaller and more secure footprint.

---

## 🔑 Authentication Flow

1. **Register / Login** → Receive a JWT access token
2. **Social Login** → OAuth2 via Google redirects back with a session/token
3. **Protected Routes** → Include `Authorization: Bearer <token>` in request headers

---

## 📡 API Base URL

```
https://examnotes-ai-springboot-backend.onrender.com
```

> **Note:** The service is hosted on Render's free tier, so the first request after inactivity may take ~30 seconds to spin up (cold start).

---

## 🤝 Contributing

1. Fork the repository
2. Create your feature branch: `git checkout -b feature/your-feature`
3. Commit your changes: `git commit -m 'Add your feature'`
4. Push to the branch: `git push origin feature/your-feature`
5. Open a Pull Request

---

## 👨‍💻 Author

**Divyansh** — [@Divyansh1802](https://github.com/Divyansh1802)

---

## 📄 License

This project is open source. Feel free to use and modify it.
