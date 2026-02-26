# API Testing Guide

## Setup Instructions

### 1. Prerequisites
- Ensure MySQL is running on localhost:3306
- Database `receipedb` is created
- Application is running on port 8080

### 2. Start the Application
```bash
cd Receipe_Application
mvnw spring-boot:run
```

Wait for the message: `Started ReceipeApplication in X seconds`

## Testing Endpoints

### Test 1: Load Recipes from JSON

**Request:**
```bash
curl -X GET http://localhost:8080/receipe/load
```

**Expected Response:**
- Status: 200 OK
- Body: Empty (data loaded into database)

**Verification:**
Check database:
```sql
SELECT COUNT(*) FROM receipe;
```

---

### Test 2: Get Top 5 Recipes (Default)

**Request:**
```bash
curl -X GET http://localhost:8080/receipe/top
```

**Expected Response:**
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
    "pageSize": 5,
    "sort": {
      "sorted": true,
      "unsorted": false,
      "empty": false
    }
  },
  "totalElements": 1,
  "totalPages": 1,
  "last": true,
  "first": true,
  "numberOfElements": 1
}
```

---

### Test 3: Get Top 10 Recipes

**Request:**
```bash
curl -X GET "http://localhost:8080/receipe/top?size=10"
```

**Expected Response:**
- Status: 200 OK
- Returns up to 10 recipes sorted by rating (descending)

---

### Test 4: Add New Recipe (Success)

**Request:**
```bash
curl -X POST http://localhost:8080/receipe/add \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Chocolate Chip Cookies",
    "cuisine": "American",
    "rating": 4.7,
    "prep_time": 15,
    "cook_time": 12,
    "description": "Classic chocolate chip cookies",
    "serves": "24 cookies"
  }'
```

**Expected Response:**
```json
{
  "receipeid": 2,
  "title": "Chocolate Chip Cookies",
  "cuisine": "American",
  "rating": 4.7,
  "prepTime": 15,
  "cookTime": 12,
  "totalTime": 27,
  "description": "Classic chocolate chip cookies",
  "nutrient": null,
  "serves": "24 cookies"
}
```

**Note:** `totalTime` is automatically calculated (15 + 12 = 27)

---

### Test 5: Add Recipe with Minimal Data

**Request:**
```bash
curl -X POST http://localhost:8080/receipe/add \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Simple Pasta",
    "cuisine": "Italian",
    "rating": 4.0,
    "prep_time": 5,
    "cook_time": 10
  }'
```

**Expected Response:**
```json
{
  "receipeid": 3,
  "title": "Simple Pasta",
  "cuisine": "Italian",
  "rating": 4.0,
  "prepTime": 5,
  "cookTime": 10,
  "totalTime": 15,
  "description": null,
  "nutrient": null,
  "serves": null
}
```

---

### Test 6: Add Recipe with Nutrient Data

**Request:**
```bash
curl -X POST http://localhost:8080/receipe/add \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Healthy Salad",
    "cuisine": "Mediterranean",
    "rating": 4.5,
    "prep_time": 10,
    "cook_time": 0,
    "description": "Fresh and healthy salad",
    "nutrient": "{\"calories\": 150, \"protein\": 5, \"carbs\": 20, \"fat\": 8}",
    "serves": "2"
  }'
```

**Expected Response:**
```json
{
  "receipeid": 4,
  "title": "Healthy Salad",
  "cuisine": "Mediterranean",
  "rating": 4.5,
  "prepTime": 10,
  "cookTime": 0,
  "totalTime": 10,
  "description": "Fresh and healthy salad",
  "nutrient": "{\"calories\": 150, \"protein\": 5, \"carbs\": 20, \"fat\": 8}",
  "serves": "2"
}
```

---

### Test 7: Invalid Request (Missing Required Fields)

**Request:**
```bash
curl -X POST http://localhost:8080/receipe/add \
  -H "Content-Type: application/json" \
  -d '{
    "cuisine": "Italian",
    "rating": 4.0
  }'
```

**Expected Response:**
- Status: 400 Bad Request or 500 Internal Server Error
- The application will accept it but title will be null in database

---

### Test 8: Invalid JSON Format

**Request:**
```bash
curl -X POST http://localhost:8080/receipe/add \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Test Recipe"
    "cuisine": "Test"
  }'
```

**Expected Response:**
```json
{
  "timestamp": "2026-02-26T08:13:08.962+00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "JSON parse error",
  "path": "/receipe/add"
}
```

---

## Testing with Postman

### Import Collection
1. Open Postman
2. Click Import
3. Create new collection "Recipe API"
4. Add the following requests:

#### Request 1: Load Recipes
- Method: GET
- URL: `http://localhost:8080/receipe/load`

#### Request 2: Get Top Recipes
- Method: GET
- URL: `http://localhost:8080/receipe/top?size=5`

#### Request 3: Add Recipe
- Method: POST
- URL: `http://localhost:8080/receipe/add`
- Headers: `Content-Type: application/json`
- Body (raw JSON):
```json
{
  "title": "Test Recipe",
  "cuisine": "Test Cuisine",
  "rating": 4.5,
  "prep_time": 10,
  "cook_time": 20
}
```

---

## Testing with HTML Form

1. Open `test-recipe.html` in a web browser
2. Fill in the form:
   - Title: "Amish Blackberry and Strawberry Baked Oatmeal"
   - Cuisine: "Amish and Mennonite Recipes"
   - Rating: 5.0
   - Prep Time: 10
   - Cook Time: 40
3. Click "Add Recipe"
4. Check the response in the "Response" section

---

## Verification Queries

After testing, verify data in MySQL:

```sql
-- Check all recipes
SELECT * FROM receipe;

-- Check top rated recipes
SELECT title, rating FROM receipe ORDER BY rating DESC LIMIT 5;

-- Check total time calculation
SELECT title, preptime, cooktime, totaltime FROM receipe;

-- Count recipes by cuisine
SELECT cuisine, COUNT(*) as count FROM receipe GROUP BY cuisine;
```

---

## Common Issues & Solutions

### Issue 1: Connection Refused
**Solution:** Ensure the application is running on port 8080

### Issue 2: Database Connection Error
**Solution:** Check MySQL is running and credentials in `application.properties` are correct

### Issue 3: 404 Not Found
**Solution:** Verify the endpoint URL is correct: `/receipe/` not `/recipe/`

### Issue 4: Null Values in Database
**Solution:** Ensure JSON field names use snake_case (`prep_time`, not `prepTime`)
