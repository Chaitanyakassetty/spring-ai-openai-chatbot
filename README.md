# 🤖 Spring Boot OpenAI Chatbot

A RESTful AI chatbot backend application developed using **Java 21, Spring Boot 4, and OpenAI API**.

This project demonstrates how to integrate OpenAI's Chat Completions API into a Spring Boot application using **RestTemplate**.

The application accepts user messages through REST APIs, sends them to the **GPT-4o Mini** model, and returns AI-generated responses in JSON format.

> Note: This project uses direct OpenAI REST API integration rather than the Spring AI framework.

---

## 🚀 Features

- RESTful API development using Spring Boot
- OpenAI Chat Completions API integration
- GPT-4o Mini model for AI-generated responses
- HTTP communication using RestTemplate
- JSON-based request and response handling
- Layered architecture (Controller, Service, DTO)
- Lombok integration to reduce boilerplate code
- Secure API key configuration
- Maven-based dependency management
- API testing using Postman

---

## 🛠️ Tech Stack

| Technology | Description |
|------------|-------------|
| Java 21 | Programming Language |
| Spring Boot 4.0.5 | Backend Framework |
| Spring Web MVC | REST API Development |
| OpenAI API | AI Integration |
| GPT-4o Mini | AI Language Model |
| RestTemplate | HTTP Client |
| Maven | Build Tool |
| Lombok | Boilerplate Code Reduction |
| Eclipse IDE | Development Environment |
| Postman | API Testing |
| Git & GitHub | Version Control |

---

## 📂 Project Structure

```text
with.openai/
│
├── src/
│   ├── main/
│   │   ├── java/com/chaitu/with/openai/
│   │   │   │
│   │   │   ├── Application.java
│   │   │   │
│   │   │   ├── controller/
│   │   │   │   └── AiController.java
│   │   │   │
│   │   │   ├── dto/
│   │   │   │   ├── ChatInpData.java
│   │   │   │   └── OpenAIRequest.java
│   │   │   │
│   │   │   └── service/
│   │   │       └── AiService.java
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│       └── java/
│
├── .gitignore
├── .gitattributes
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

**Note:** `application.properties` is excluded from Git tracking to protect sensitive API credentials.

---

## 🏗️ Application Architecture

```text
        Client / Postman
               |
               | HTTP POST Request
               v
        +----------------+
        |  AiController  |
        +----------------+
               |
               | chat(message)
               v
        +----------------+
        |   AiService    |
        +----------------+
               |
               | RestTemplate
               v
        +----------------+
        |   OpenAI API   |
        |  GPT-4o Mini   |
        +----------------+
               |
               | AI Response
               v
        +----------------+
        |   AiService    |
        +----------------+
               |
               | Extract Response
               v
        +----------------+
        |  AiController  |
        +----------------+
               |
               v
          Client / Postman
```

---

## 🌐 REST API Endpoints

### 1️⃣ Server Health Check

**Method:** GET

**Endpoint:**

```http
GET http://localhost:8080/
```

**Response:**

```text
Server is running
```

This endpoint verifies that the Spring Boot application is running.

---

### 2️⃣ AI Chat API

**Method:** POST

**Endpoint:**

```http
POST http://localhost:8080/ai/chat
```

**Headers:**

```http
Content-Type: application/json
```

**Request Body:**

```json
{
  "message": "Explain Java in simple terms"
}
```

**Example AI-generated content:**

```json
{
  "answer": "Java is a high-level, object-oriented programming language used to build web, mobile, and enterprise applications."
}
```

**Important:** The current service extracts the AI response as a Java `String`. Although the model is instructed to generate JSON, the controller does not parse that text into a structured JSON object. The example above illustrates the expected AI-generated content, not a guaranteed HTTP response structure.

---

## ⚙️ How the Application Works

### Step 1: Receive User Message

The client sends a POST request to:

```http
POST /ai/chat
```

The controller receives the request using:

```java
@RequestBody ChatInpData chatInpData
```

### Step 2: Pass Message to Service

The controller calls:

```java
aiService.chat(chatInpData.getMessage());
```

### Step 3: Prepare OpenAI Request

The service creates a message with:

```java
message.setRole("user");
message.setContent(
    userMessage + ". Please return out put in the json format "
);
```

### Step 4: Configure AI Model

```java
openAIRequest.setModel("gpt-4o-mini");
```

### Step 5: Configure JSON Response Format

```java
Map<String, String> responseTypeMap = new HashMap<>();

responseTypeMap.put("type", "json_object");

openAIRequest.setResponse_format(responseTypeMap);
```

### Step 6: Configure HTTP Headers

```java
HttpHeaders headers = new HttpHeaders();

headers.setContentType(MediaType.APPLICATION_JSON);

headers.setBearerAuth(openApiKey);
```

### Step 7: Call OpenAI API

```java
ResponseEntity<Map> response =
    restTemplate.postForEntity(
        apiUrl,
        entity,
        Map.class
    );
```

The request is sent to:

```text
https://api.openai.com/v1/chat/completions
```

### Step 8: Extract AI Response

The service extracts the generated content from:

```text
choices[0].message.content
```

Finally, the response is returned to the client.

---

## 🔐 API Key Configuration

For security reasons, the OpenAI API key should not be committed to GitHub.

Create the following file:

```text
src/main/resources/application.properties
```

Add:

```properties
spring.application.name=with.openai

openai.api.key=${OPENAI_API_KEY}
```

Configure the `OPENAI_API_KEY` environment variable on your local machine.

For example, in Git Bash:

```bash
export OPENAI_API_KEY="your-openai-api-key"
```

The service accesses the API key using:

```java
@Value("${openai.api.key}")
private String openApiKey;
```

### Security Best Practices

- Never hardcode API keys in Java source files.
- Never commit API keys to GitHub.
- Use environment variables for sensitive credentials.
- Keep `application.properties` in `.gitignore`.
- Revoke exposed or compromised API keys.

---

## 🚀 Installation and Setup

### Prerequisites

Install the following:

- Java JDK 21
- Git
- Eclipse IDE or IntelliJ IDEA
- Postman
- OpenAI API Key

Maven installation is optional because the project includes Maven Wrapper.

### Step 1: Clone the Repository

```bash
git clone https://github.com/Chaitanyakassetty/spring-ai-openai-chatbot.git
```

### Step 2: Navigate to Project Directory

```bash
cd spring-ai-openai-chatbot
```

### Step 3: Configure OpenAI API Key

Create:

```text
src/main/resources/application.properties
```

Configure the application name and API key as described above.

### Step 4: Run the Application

On Windows:

```bash
./mvnw.cmd spring-boot:run
```

On Linux/macOS:

```bash
./mvnw spring-boot:run
```

The application runs on:

```text
http://localhost:8080
```

Unless another server port is configured.

### Step 5: Test Using Postman

**HTTP Method:**

```text
POST
```

**URL:**

```text
http://localhost:8080/ai/chat
```

**Body → raw → JSON:**

```json
{
  "message": "What is Spring Boot?"
}
```

Click **Send** to receive the AI-generated response.

---

## 🔮 Future Enhancements

- Add conversation history
- Implement exception handling
- Add input validation
- Improve response parsing
- Implement structured JSON responses
- Add authentication and authorization
- Implement API rate limiting
- Integrate Swagger/OpenAPI documentation
- Build a frontend chatbot interface
- Add automated unit and integration tests
- Deploy the application to a cloud platform

---

## 👨‍💻 Author

**Chaitanya Kassetty**

---

## ⭐ Support

If you find this project useful, consider giving the repository a star!

**Happy Coding! 🚀**
