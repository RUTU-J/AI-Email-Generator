# 🚀 AI Email Generator

An AI-powered Email Generator Backend built using **Java Spring Boot** and the **Google Gemini API**. This application generates professional email content based on user input through REST APIs.

---

## 📌 Features

- ✨ AI-powered email generation
- 🤖 Google Gemini API integration
- ⚡ RESTful API using Spring Boot
- 🔐 Secure API key management using Environment Variables
- 📦 Maven project structure
- ☁️ Ready for Docker & CI/CD deployment

---

## 🛠️ Tech Stack

- Java 21
- Spring Boot
- Maven
- Google Gemini API
- REST API
- Git & GitHub

---

## 📂 Project Structure

```
AI-Email-Generator
│
├── src
│   ├── main
│   └── test
│
├── pom.xml
├── README.md
├── .gitignore
└── mvnw
```

---

## ⚙️ Prerequisites

Before running the project, install:

- Java 21
- Maven
- Git
- Gemini API Key

---

## 🔑 Environment Variable

Create an environment variable named:

```
GEMINI_API_KEY=YOUR_API_KEY
```

Do **not** hardcode your API key inside the source code.

---

## ▶️ Clone the Repository

```bash
git clone https://github.com/RUTU-J/AI-Email-Generator.git
```

Move into the project directory:

```bash
cd AI-Email-Generator
```

---

## ▶️ Run the Application

Using Maven:

```bash
mvn spring-boot:run
```

or

```bash
./mvnw spring-boot:run
```

The application starts on:

```
http://localhost:8080
```

---

## 📡 API Endpoint

Example endpoint:

```
POST /api/email/generate
```

Example Request:

```json
{
  "subject": "Leave Application",
  "tone": "Professional",
  "purpose": "Request leave for 2 days"
}
```

---

## 📈 Future Improvements

- Docker Support
- Docker Compose
- GitHub Actions CI/CD
- AWS EC2 Deployment
- Nginx Reverse Proxy
- Kubernetes Deployment
- Monitoring & Logging

---

## 📚 Learning Objectives

This project is part of my learning journey in:

- Spring Boot
- REST APIs
- Docker
- CI/CD
- Cloud Deployment
- DevOps Fundamentals

---

## 👨‍💻 Author

**Rutuja Khade**

GitHub: https://github.com/RUTU-J

---

