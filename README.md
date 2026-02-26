# Recipe Application - REST API

A Spring Boot REST API for managing recipes with JSON data ingestion capabilities.

## Features
- Load recipes from JSON file
- Get top-rated recipes with pagination
- Add new recipes with automatic total time calculation
- MySQL database integration

## Prerequisites
- Java 17 or higher
- Maven 3.6+
- MySQL 8.0+

## Database Setup

### 1. Create Database
```sql
CREATE DATABASE receipedb;
USE receipedb;
```

### 2. Create Table
The application uses JPA auto-generation, but you can manually create the table:
```sql
CREATE TABLE receipe (
    receipeid INT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(255),
    cuisine VARCHAR(255),
    rating FLOAT,
    preptime INT,
    cooktime INT,
    totaltime INT,
    description TEXT,
    nutrient JSON,
    serves VARCHAR(50)
);
```

### 3. Configure Database Connection
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/receipedb
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
```

## Installation & Running

### 1. Clone the repository
```bash
cd Receipe_Application
```

### 2. Build the project
```bash
mvnw clean install
```

### 3. Run the application
```bash
mvnw spring-boot:run
```

The API will start on `http://localhost:8080`

## API Endpoints

### 1. Load Recipes from JSON
**Endpoint:** `GET /receipe/load`

**Description:** Loads recipes from `recipes.json` file into the database

**Example:**
```bash
curl http://localhost:8080/receipe/load
```

### 2. Get Top Recipes
**Endpoint:** `GET /receipe/top?size={number}`

**Description:** Returns top-rated recipes with pagination

**Parameters:**
- `size` (optional, default=5): Number of recipes to return

**Example:**
```bash
curl http://localhost:8080/receipe/top?size=10
```

**Success Response (200 OK):**
```json
{
  "content": [
    {
      "receipeid": 1,
      "title": "Amish Blackberry and Strawberry Baked Oatmeal",
      "cuisine": "Amish and Mennonite Recipes",
      "rating": 5.0,
      "prepTime": 10,
      "cookTime": 40,
      "totalTime": 50,
      "description": null,
      "nutrient": null,
      "serves": null
    }
  ],
  "pageable": {
    "pageNumber": 0,
    "pageSize": 5
  },
  "totalElements": 1,
  "totalPages": 1
}
```

### 3. Add New Recipe
**Endpoint:** `POST /receipe/add`

**Description:** Adds a new recipe to the database

**Request Body:**
```json
{
  "title": "Chocolate Cake",
  "cuisine": "Dessert",
  "rating": 4.5,
  "prep_time": 15,
  "cook_time": 30,
  "description": "Delicious chocolate cake",
  "serves": "8"
}
```

**Success Response (200 OK):**
```json
{
  "receipeid": 2,
  "title": "Chocolate Cake",
  "cuisine": "Dessert",
  "rating": 4.5,
  "prepTime": 15,
  "cookTime": 30,
  "totalTime": 45,
  "description": "Delicious chocolate cake",
  "nutrient": null,
  "serves": "8"
}
```

**Example using curl:**
```bash
curl -X POST http://localhost:8080/receipe/add \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Chocolate Cake",
    "cuisine": "Dessert",
    "rating": 4.5,
    "prep_time": 15,
    "cook_time": 30,
    "description": "Delicious chocolate cake",
    "serves": "8"
  }'
```

**Error Response (400 Bad Request):**
```json
{
  "timestamp": "2026-02-26T08:13:08.962+00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Validation failed",
  "path": "/receipe/add"
}
```

## Testing

### Using the HTML Test Page
1. Open `test-recipe.html` in a browser
2. Fill in the form fields
3. Click "Add Recipe"
4. View the response

### Using Postman
1. Import the collection from `postman_collection.json`
2. Run the requests

### Manual Testing
```bash
# Test GET top recipes
curl http://localhost:8080/receipe/top

# Test POST add recipe
curl -X POST http://localhost:8080/receipe/add \
  -H "Content-Type: application/json" \
  -d '{"title":"Test Recipe","cuisine":"Test","rating":4.0,"prep_time":10,"cook_time":20}'
```

## Project Structure
```
Receipe_Application/
├── src/
│   ├── main/
│   │   ├── java/com/example/Receipe_Application/
│   │   │   ├── Controller/
│   │   │   │   └── ReceipeController.java
│   │   │   ├── Model/
│   │   │   │   └── Receipe.java
│   │   │   ├── Repository/
│   │   │   │   └── ReceipeRepository.java
│   │   │   ├── Service/
│   │   │   │   └── ReceipeService.java
│   │   │   └── ReceipeApplication.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── recipes.json
│   └── test/
├── pom.xml
└── README.md
```

## Technologies Used
- Spring Boot 3.4.6
- Spring Data JPA
- MySQL 8.0
- Jackson (JSON processing)
- Lombok
- Maven

## Notes
- The `totalTime` field is automatically calculated as `prepTime + cookTime` before saving
- JSON field names use snake_case (`prep_time`) while Java uses camelCase (`prepTime`)
- The application uses JPA auto-generation for database schema updates
