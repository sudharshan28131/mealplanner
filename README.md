# 🍽️ MealPlanner – Nutrition-Based Recipe Recommendation Backend

<p align="center">
  **A nutrition and budget-based recipe recommendation backend built using Java and Spring Boot.**
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=openjdk" />
  <img src="https://img.shields.io/badge/Spring%20Boot-4.2.0-brightgreen?style=for-the-badge&logo=springboot" />
  <img src="https://img.shields.io/badge/PostgreSQL-Database-blue?style=for-the-badge&logo=postgresql" />
  <img src="https://img.shields.io/badge/Maven-Build-red?style=for-the-badge&logo=apachemaven" />
  <img src="https://img.shields.io/badge/Tests-22%20Passed-success?style=for-the-badge" />
</p>

---

## Overview

MealPlanner is a RESTful backend application that recommends recipes based on a user's nutritional goals, selected ingredients, and budget.

Users can select a nutritional category such as Protein, Carbohydrates, or Calcium, choose an ingredient, and specify their budget per person and number of servings. The backend filters available recipes, ranks them according to the selected nutritional category, and calculates the total cost.

The application also integrates with TheMealDB API to retrieve complete recipe information, including ingredients and cooking instructions.

## Features

- Nutrition categories: Protein, Carbohydrates, and Calcium.
- Ingredient filtering based on nutritional categories.
- Budget-based recipe recommendations.
- Nutrition-based recipe sorting.
- Automatic calculation of total cost and remaining budget.
- Recipe CRUD operations (Create, Read, Update, Delete).
- External recipe details using TheMealDB API.
- Input validation and centralized exception handling.
- REST API documentation using Swagger / OpenAPI.
- Automated unit and integration testing.

## How It Works

The recommendation process follows this workflow:

```text
User Request
     |
     v
Select Nutrition Category
     |
     v
Select Ingredient
     |
     v
Enter Budget and Servings
     |
     v
Spring Boot REST API
     |
     v
PostgreSQL Database
     |
     v
Filter Recipes Based On:
- Nutrition Category
- Selected Ingredient
- Budget Per Person
     |
     v
Sort By Nutritional Value
     |
     v
Return Recipe Recommendations
     |
     v
Fetch Complete Recipe Details
Using TheMealDB API
```

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Backend programming language |
| Spring Boot | REST API development |
| Spring Data JPA | Database operations |
| Hibernate | Object-relational mapping |
| PostgreSQL | Relational database |
| Maven | Build and dependency management |
| Swagger / OpenAPI | API documentation |
| TheMealDB API | External recipe information |
| JUnit 5 | Automated testing |
| Mockito | Unit testing and mocking |
| MockMvc | REST controller testing |
| Testcontainers | PostgreSQL integration testing |
| Thunder Client | Manual API testing |

## API Endpoints

### Nutrition and Ingredients

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/categories` | Retrieve nutrition categories |
| GET | `/api/ingredients` | Retrieve all ingredients |
| GET | `/api/categories/{categoryId}/ingredients` | Retrieve ingredients by category |

### Recipe Recommendations

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/recipes/recommend` | Retrieve budget-based recipe recommendations |

### Recipe Management

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/recipes` | Retrieve all recipes |
| GET | `/api/recipes/{id}` | Retrieve a recipe by ID |
| POST | `/api/recipes` | Create a new recipe |
| PUT | `/api/recipes/{id}` | Update an existing recipe |
| DELETE | `/api/recipes/{id}` | Delete a recipe |

### External Recipe Integration

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/recipes/external/{mealId}` | Fetch recipe details using TheMealDB ID |
| GET | `/api/recipes/{recipeId}/details` | Fetch external details for a stored recipe |

## API Usage Example

### Recipe Recommendation Request

```http
GET /api/recipes/recommend?category=Protein&ingredient=Chicken&budget=100&servings=2
```

### Request Parameters

| Parameter | Example | Description |
|---|---|---|
| category | Protein | Selected nutritional category |
| ingredient | Chicken | Preferred main ingredient |
| budget | 100 | Maximum budget per person |
| servings | 2 | Number of servings |

### Example Response

```json
{
  "name": "Chicken Tikka",
  "mainIngredient": "Chicken",
  "costPerPerson": 70,
  "proteinPerPerson": 38,
  "servings": 2,
  "totalCost": 140,
  "totalBudget": 200,
  "remainingBudget": 60
}
```

*Note: Nutritional and cost values in the demonstration database are sample estimates.*

## External API Integration

The application integrates with [TheMealDB](https://www.themealdb.com/) to retrieve complete recipe information.

The application uses a lightweight data-storage approach:

- Stores recipe metadata and external API identifiers in PostgreSQL.
- Retrieves complete recipe details when requested.
- Fetches available cooking instructions, ingredients, and measurements.
- Avoids storing duplicate external recipe information in the local database.

## Database Design

The application uses PostgreSQL to manage nutritional information, ingredients, and recipe metadata.

**Core entities:**

- `NutritionCategory` – Stores nutritional categories.
- `Ingredient` – Stores available ingredients.
- `CategoryIngredient` – Maps ingredients to nutritional categories.
- `Recipe` – Stores recipe metadata, estimated nutritional values, cost, and external API ID.

## Getting Started

### Prerequisites

- Java 21
- PostgreSQL
- Maven
- Docker Desktop (required for Testcontainers integration tests)
- Git

### 1. Clone the Repository

```bash
git clone https://github.com/sudharshan28131/mealplanner.git
```

### 2. Navigate to the Project

```bash
cd mealplanner
```

### 3. Configure PostgreSQL

Create a PostgreSQL database:

```sql
CREATE DATABASE mealplanner;
```

Configure the database connection in `application.properties` or through environment variables.

### 4. Run the Application

**Windows:**

```powershell
.\mvnw.cmd spring-boot:run
```

**Linux / macOS:**

```bash
./mvnw spring-boot:run
```

The application runs at:

```text
http://localhost:8080
```

### 5. Swagger Documentation

Once the application is running, access the interactive API documentation:

[http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

## Testing

The project includes automated tests covering:

- Recipe management service operations.
- REST controller endpoints.
- Recipe repository operations.
- Nutrition-based recommendation logic.
- PostgreSQL database integration.

Run the complete test suite on Windows:

```powershell
.\mvnw.cmd clean test
```

**Latest test results:**

```text
Tests run: 22
Failures: 0
Errors: 0
Skipped: 0

BUILD SUCCESS
```

## Project Structure

```text
mealplanner/
│
├── src/
│   ├── main/
│   │   ├── java/com/sudha/mealplanner/
│   │   │   ├── controller/
│   │   │   ├── dto/
│   │   │   ├── entity/
│   │   │   ├── exception/
│   │   │   ├── external/
│   │   │   ├── repository/
│   │   │   ├── service/
│   │   │   └── MealplannerApplication.java
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│       └── java/com/sudha/mealplanner/
│
├── .gitignore
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

## Project Status

**Backend MVP completed.**

Implemented components include REST APIs, PostgreSQL integration, nutrition-based recipe recommendations, budget calculations, external API integration, recipe CRUD operations, validation, exception handling, Swagger documentation, and automated tests.

## Author

**Sudharshan K**

GitHub: [sudharshan28131](https://github.com/sudharshan28131)

Project Repository: [MealPlanner](https://github.com/sudharshan28131/mealplanner)

---

<p align="center">
  Built using Java and Spring Boot.
</p>