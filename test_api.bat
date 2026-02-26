@echo off
REM Recipe API Test Script for Windows
REM This script tests all API endpoints

set BASE_URL=http://localhost:8080

echo =========================================
echo Recipe API Testing Script
echo =========================================
echo.

REM Test 1: Load Recipes
echo Test 1: Loading recipes from JSON...
curl -X GET "%BASE_URL%/receipe/load"
echo.
echo.

REM Test 2: Get Top Recipes
echo Test 2: Getting top 5 recipes...
curl -X GET "%BASE_URL%/receipe/top"
echo.
echo.

REM Test 3: Get Top 10 Recipes
echo Test 3: Getting top 10 recipes...
curl -X GET "%BASE_URL%/receipe/top?size=10"
echo.
echo.

REM Test 4: Add New Recipe
echo Test 4: Adding new recipe...
curl -X POST "%BASE_URL%/receipe/add" ^
  -H "Content-Type: application/json" ^
  -d "{\"title\":\"Test Chocolate Cake\",\"cuisine\":\"Dessert\",\"rating\":4.5,\"prep_time\":15,\"cook_time\":30,\"description\":\"Delicious test cake\",\"serves\":\"8\"}"
echo.
echo.

REM Test 5: Add Minimal Recipe
echo Test 5: Adding recipe with minimal data...
curl -X POST "%BASE_URL%/receipe/add" ^
  -H "Content-Type: application/json" ^
  -d "{\"title\":\"Simple Test Recipe\",\"cuisine\":\"Test\",\"rating\":4.0,\"prep_time\":5,\"cook_time\":10}"
echo.
echo.

echo =========================================
echo Testing Complete
echo =========================================
pause
