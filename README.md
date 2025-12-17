# Spring Boot User Management API

A simple and clean RESTful API for managing users, built with Spring Boot. This project serves as a practical example of building a REST API with a layered architecture, making it a great starting point for beginners learning Spring Boot.

## Features

*   **CRUD Operations:** Perform Create, Read, and Update operations on users.
*   **RESTful API:** Exposes a set of RESTful endpoints for user management.
*   **Layered Architecture:** Follows a classic layered architecture with `Controller`, `Service`, and `Repository` layers.
*   **In-Memory Database:** Uses an in-memory H2 database by default, requiring no external database setup.
*   **Maven-based:** The project is built and managed using Apache Maven.

## Technologies Used

*   **Java**
*   **Spring Boot**
*   **Spring Web:** For building RESTful web services.
*   **Spring Data JPA:** For database interaction.
*   **H2 Database:** An in-memory database.
*   **Maven:** For project build and dependency management.

## Getting Started

Follow these instructions to get a copy of the project up and running on your local machine for development and testing purposes.

### Prerequisites

*   **Java Development Kit (JDK):** Version 17 or later.
*   **Apache Maven:** A recent version of Maven.

### Installation

1.  **Clone the repository:**
    ```bash
    git clone https://github.com/your-username/your-repository-name.git
    cd your-repository-name
    ```

2.  **Build the project:**
    Use Maven to build the project and download dependencies.
    ```bash
    mvn clean install
    ```

### Running the Application

You can run the application using the Spring Boot Maven plugin:

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`.

## API Endpoints

The following are the available API endpoints for user management:

### Get All Users

*   **URL:** `/users`
*   **Method:** `GET`
*   **Description:** Retrieves a list of all users.
*   **Example Response:**
    ```json
    [
        {
            "id": 1,
            "name": "John Doe",
            "email": "john.doe@example.com",
            "isActive": true
        },
        {
            "id": 2,
            "name": "Jane Doe",
            "email": "jane.doe@example.com",
            "isActive": true
        }
    ]
    ```

### Add a New User

*   **URL:** `/adduser`
*   **Method:** `POST`
*   **Description:** Creates a new user.
*   **Request Body:**
    ```json
    {
        "name": "New User",
        "email": "new.user@example.com"
    }
    ```
*   **Example Response:**
    ```json
    {
        "id": 3,
        "name": "New User",
        "email": "new.user@example.com",
        "isActive": true
    }
    ```

### Update a User

*   **URL:** `/updateuser`
*   **Method:** `POST`
*   **Description:** Updates an existing user's information.
*   **Request Body:**
    ```json
    {
        "id": 1,
        "name": "John Doe Updated",
        "email": "john.doe.updated@example.com"
    }
    ```
*   **Example Response:**
    ```json
    {
        "id": 1,
        "name": "John Doe Updated",
        "email": "john.doe.updated@example.com",
        "isActive": true
    }
    ```

*Note: The `/serviceusers` endpoint is also available and is a duplicate of `/users`.*

## Project Structure

The project follows a standard layered architecture:

*   `src/main/java/com/example/demo`
    *   `controller`: Contains the REST controllers that handle HTTP requests.
    *   `model`: Contains the JPA entity classes.
    *   `repository`: Contains the Spring Data JPA repositories for database access.
    *   `service`: Contains the business logic of the application.
