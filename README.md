# Airbnb Clone Backend

This repository contains the backend service for the Airbnb Clone application. It is built with **Spring Boot**, utilizing **MVC concepts** within a **monolithic architecture**.

## Prerequisites

### For Local Setup (Running the Codebase Directly):
* **JDK:** Java Development Kit (e.g., JDK 17 or later - *Specify exact version if known*).
* **Maven / Gradle:** The project's build tool (*Specify which one: Maven or Gradle*). Ensure it's installed or use the included wrapper (`mvnw` or `gradlew`).
* **PostgreSQL:** A running PostgreSQL server instance.

## Features

* User authentication (Guests & Hotel Managers)

* Hotel listing, search, and booking

* Payment handling using Stripe

* Dynamic pricing with Decorator Design Pattern

* Role-based access control

* RESTful API design

## Local Setup (Running from Codebase)

Follow these steps to set up and run the backend service directly on your local machine:

1.  **Clone the Repository:**
    * Fork this repository (`https://github.com/ravi2552/Hotel-Booking-App-SpringBoot`) on GitHub.
    * Clone your forked repository to your local machine:
        ```bash
        git clone [https://github.com/YOUR_GITHUB_USERNAME/airBnbApp.git](https://www.google.com/search?q=https://github.com/YOUR_GITHUB_USERNAME/airBnbApp.git)
        cd airBnbApp
        ```
    *(Replace `YOUR_GITHUB_USERNAME` with your actual GitHub username)*

2.  **Set Up PostgreSQL Database:**
    * Ensure you have PostgreSQL server installed and running locally.
    * Create a new database named `airBnb`. You can use tools like `psql`, pgAdmin, or your preferred database client:
        ```sql
        CREATE DATABASE airBnb;
        ```

3.  **Configure Application Properties:**
```properties
# PostgreSQL Database Configuration
spring.datasource.url=jdbc:postgresql://localhost:5432/airbnb
spring.datasource.username=postgres
spring.datasource.password=your_password

# Application server port
server.port=8080

# Context path (optional)
 server.servlet.context-path=/api/v1

# Secret key for JWT token
app.jwt.secret=your_jwt_secret_key

# Stripe API keys
stripe.secret.key=your_stripe_secret_key

# Webhook secret for verifying Stripe events
stripe.webhook.secret=your_stripe_webhook_secret
```


4.  **Build and Run the Application:**
    * **Using IDE:** You can typically run the application directly from your IDE (like IntelliJ IDEA or VS Code) by finding the main application class (e.g., `AirBnbAppApplication.java`) and using the IDE's "Run" command.
    * **Using Build Tool Wrapper (Recommended):** Open a terminal in the project's root directory and use the Maven or Gradle wrapper:
        * **If using Maven:**
            ```bash
            ./mvnw spring-boot:run
            ```
        * **If using Gradle:**
            ```bash
            ./gradlew bootRun
            ```
5.  **Stopping the Local Server:**
    * If running via the terminal (`mvnw` or `gradlew`), press `Ctrl+C` in that terminal.
    * If running via your IDE, use the "Stop" button in the IDE's run/debug console.


---

## API Documentation (Swagger UI)

Once the backend server is running (either locally or via Docker), you can access the interactive API documentation powered by Swagger UI:

* **Default Swagger UI URL:** [http://localhost:8080/api/v1/swagger-ui/index.html#/](http://localhost:8080/api/v1/swagger-ui/index.html#/)

  *(Note: The port `8080` might differ if you have modified the configuration or if the port is already in use.)*

---


## API Endpoint Samples (Screenshots)

Here are some example screenshots from the Swagger UI demonstrating available API endpoints:

* **Example 1:**
  ![Swagger UI - Endpoint Group 1](./public/swagger-ui-1.png "API Sample - Group 1")

* **Example 2:**
  ![Swagger UI - Endpoint Group 2](./public/swagger-ui-2.png "API Sample - Group 2")

* **Example 3:**
  ![Swagger UI - Endpoint Detail 1](./public/swagger-ui-3.png "API Sample - Detail 1")

* **Example 4:**
  ![Swagger UI - Endpoint Detail 2](./public/swagger-ui-4.png "API Sample - Detail 2")

* **Example 5:**
  ![Swagger UI - Endpoint Detail 3](./public/swagger-ui-5.png "API Sample - Detail 3")

