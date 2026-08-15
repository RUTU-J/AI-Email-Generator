# AI Email Generator

An AI-powered email generation backend built with Spring Boot and the Google Gemini API.

## Features

- Generate professional emails using AI
- REST API built with Spring Boot
- Gemini API integration
- Environment variable support for API keys
- Ready for Docker deployment

## Tech Stack

- Java 21
- Spring Boot
- Maven
- Google Gemini API
- Git & GitHub

## Project Structure

```
src/
pom.xml
README.md
```

## Prerequisites

- Java 21
- Maven
- Gemini API Key

## Environment Variable

Set the following environment variable before running:

```text
GEMINI_API_KEY=your_api_key
```

## Run Locally

Clone the repository:

```bash
git clone https://github.com/<your-username>/<repository-name>.git
```

Go to the project directory:

```bash
cd <repository-name>
```

Run the project:

```bash
mvn spring-boot:run
```

The application will start at:

```text
http://localhost:8080
```

## API Endpoint

Example:

```http
POST /api/email/generate
```

## Future Improvements

- Docker support
- CI/CD with GitHub Actions
- AWS EC2 deployment
- Kubernetes deployment

## Author

**Rutuja Khade**