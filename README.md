# Base Java Mobile Backend

This project is a robust and scalable base repository for a mobile application backend, built with Spring Boot. It provides a ready-to-use foundation for features like user authentication, authorization, and a complete RESTful API setup. The primary authentication mechanism is a secure OTP (One-Time Password) based flow, which is ideal for mobile applications.

## ✨ Features

- **RESTful API**: A complete REST API built with Spring Boot 3.
- **Secure Authentication**: Stateless authentication using JSON Web Tokens (JWT).
- **OTP-Based Login**: A seamless and secure login/registration flow using OTPs sent to the user's mobile number.
- **Role-Based Access Control**: Pre-configured security for differentiating between user roles (e.g., `USER` and `ADMIN`).
- **Data Persistence**: Integrated with Spring Data JPA and Hibernate for database operations.
- **Database Support**: Comes with a pre-configured setup for a PostgreSQL database.
- **Global Exception Handling**: Centralized exception handling to provide consistent and meaningful error responses.
- **Validation**: Built-in request validation using `spring-boot-starter-validation`.

## 🛠️ Technologies Used

- **Framework**: Spring Boot 3.5.6
- **Language**: Java 17
- **Authentication**: Spring Security, JSON Web Token (JWT)
- **Database**: Spring Data JPA (Hibernate), PostgreSQL
- **Build Tool**: Maven
- **Utilities**: Lombok

## 📋 Prerequisites

Before you begin, ensure you have the following installed on your local machine:

- JDK 17 or later
- Apache Maven
- A running instance of PostgreSQL

## 🚀 Getting Started

Follow these steps to get the project up and running on your local machine.

### 1. Clone the Repository

```bash
git clone <your-repository-url>
cd base-java-mobile
````

### 2. Configure the Application

Open the `src/main/resources/application.properties` file and configure your database connection and JWT secret.

```properties
# PostgreSQL Database Configuration
spring.datasource.url=jdbc:postgresql://localhost:5432/your_database_name
spring.datasource.username=your_postgres_username
spring.datasource.password=your_postgres_password
spring.jpa.hibernate.ddl-auto=update
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect

# JWT Secret Key
# Generate a secure, base64-encoded secret key
# You can use an online tool or the following Java code to generate one:
# import java.util.Base64;
# import javax.crypto.KeyGenerator;
# KeyGenerator keyGen = KeyGenerator.getInstance("HmacSHA256");
# System.out.println(Base64.getEncoder().encodeToString(keyGen.generateKey().getEncoded()));
jwt.secret=your-super-secret-and-long-base64-encoded-key
```

### 3. Build and Run the Application

You can build and run the project using the Spring Boot Maven plugin:

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`.

## 📡 API Endpoints

The API is structured for user authentication and interaction. Below are the primary endpoints.

### Authentication

#### 1. Generate OTP

This endpoint initiates the login or registration process by sending an OTP to the user's phone number.

* **URL**: `/api/auth/generate-otp`
* **Method**: `POST`
* **Request Body**:

```json
{
  "countryCode": "+91",
  "phoneNumber": "9876543210"
}
```

* **Success Response (200 OK)**:

```json
{
  "status": true,
  "code": 210,
  "message": "Otp Generated Successfully",
  "data": {
    "otp": "123456"
  }
}
```

#### 2. Validate OTP and Get JWT

This endpoint validates the OTP and, if successful, returns a JWT. If the user is new, an account is created automatically.

* **URL**: `/api/auth/validate-otp`
* **Method**: `POST`
* **Request Body**:

```json
{
  "countryCode": "+91",
  "phoneNumber": "9876543210",
  "otpCode": "123456"
}
```

* **Success Response (200 OK)**:

```json
{
  "status": true,
  "code": 211,
  "message": "Otp Verified Successfully.",
  "data": {
    "token": "eyJhbGciOiJIUzI1NiJ9..."
  }
}
```

### Protected Endpoints

To access protected endpoints, you must include the JWT in the `Authorization` header.

* **Header**: `Authorization: Bearer <your-jwt-token>`

**Example User Endpoint**:

* **URL**: `/api/some-user-endpoint`
* **Method**: `GET`
* **Access**: Requires `ROLE_USER` or `ROLE_ADMIN`

**Example Admin Endpoint**:

* **URL**: `/api/admin/some-admin-endpoint`
* **Method**: `GET`
* **Access**: Requires `ROLE_ADMIN`

## 🔐 Authentication Flow

1. The user enters their phone number in the mobile app and requests an OTP. The app calls the **Generate OTP** endpoint.
2. The backend generates a 6-digit OTP, stores it, and returns it in the response (in a real-world scenario, this would be sent via SMS).
3. The user enters the OTP in the app. The app calls the **Validate OTP** endpoint with the phone number and OTP.
4. The backend verifies the OTP.

   * If the OTP is valid, it checks if a user exists for that contact. If not, it creates a new user with default details and the `ROLE_USER`.
   * It then generates a JWT and returns it to the app.
5. The mobile app stores this JWT and includes it in the `Authorization` header for all subsequent requests to protected endpoints.

## 📝 Error Responses

The API uses a standardized error response format. In case of an error, the response body will contain:

```json
{
  "status": false,
  "code": 410,
  "message": "Invalid Otp.",
  "data": {}
}
```

Common error codes are defined in `Constants.java` and handled by the `GlobalExceptionHandler`.

| Code | Message               |
| ---- | --------------------- |
| 400  | Bad Request           |
| 401  | Unauthorized Access   |
| 404  | Not Found             |
| 410  | Invalid Otp           |
| 411  | Contact Not Found     |
| 500  | Internal Server Error |

