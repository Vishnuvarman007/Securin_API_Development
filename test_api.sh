#!/bin/bash

# Recipe API Test Script
# This script tests all API endpoints

BASE_URL="http://localhost:8080"
GREEN='\033[0;32m'
RED='\033[0;31m'
NC='\033[0m' # No Color

echo "========================================="
echo "Recipe API Testing Script"
echo "========================================="
echo ""

# Test 1: Load Recipes
echo "Test 1: Loading recipes from JSON..."
response=$(curl -s -o /dev/null -w "%{http_code}" -X GET "$BASE_URL/receipe/load")
if [ $response -eq 200 ]; then
    echo -e "${GREEN}✓ PASS${NC} - Recipes loaded successfully"
else
    echo -e "${RED}✗ FAIL${NC} - Failed to load recipes (HTTP $response)"
fi
echo ""

# Test 2: Get Top Recipes (Default)
echo "Test 2: Getting top 5 recipes (default)..."
response=$(curl -s -w "\n%{http_code}" -X GET "$BASE_URL/receipe/top")
http_code=$(echo "$response" | tail -n1)
body=$(echo "$response" | sed '$d')
if [ $http_code -eq 200 ]; then
    echo -e "${GREEN}✓ PASS${NC} - Retrieved top recipes"
    echo "Response: $body" | head -c 200
    echo "..."
else
    echo -e "${RED}✗ FAIL${NC} - Failed to get recipes (HTTP $http_code)"
fi
echo ""

# Test 3: Get Top 10 Recipes
echo "Test 3: Getting top 10 recipes..."
response=$(curl -s -o /dev/null -w "%{http_code}" -X GET "$BASE_URL/receipe/top?size=10")
if [ $response -eq 200 ]; then
    echo -e "${GREEN}✓ PASS${NC} - Retrieved top 10 recipes"
else
    echo -e "${RED}✗ FAIL${NC} - Failed to get recipes (HTTP $response)"
fi
echo ""

# Test 4: Add New Recipe (Success)
echo "Test 4: Adding new recipe..."
response=$(curl -s -w "\n%{http_code}" -X POST "$BASE_URL/receipe/add" \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Test Chocolate Cake",
    "cuisine": "Dessert",
    "rating": 4.5,
    "prep_time": 15,
    "cook_time": 30,
    "description": "Delicious test cake",
    "serves": "8"
  }')
http_code=$(echo "$response" | tail -n1)
body=$(echo "$response" | sed '$d')
if [ $http_code -eq 200 ]; then
    echo -e "${GREEN}✓ PASS${NC} - Recipe added successfully"
    echo "Response: $body"
else
    echo -e "${RED}✗ FAIL${NC} - Failed to add recipe (HTTP $http_code)"
fi
echo ""

# Test 5: Add Recipe with Minimal Data
echo "Test 5: Adding recipe with minimal data..."
response=$(curl -s -w "\n%{http_code}" -X POST "$BASE_URL/receipe/add" \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Simple Test Recipe",
    "cuisine": "Test",
    "rating": 4.0,
    "prep_time": 5,
    "cook_time": 10
  }')
http_code=$(echo "$response" | tail -n1)
if [ $http_code -eq 200 ]; then
    echo -e "${GREEN}✓ PASS${NC} - Minimal recipe added successfully"
else
    echo -e "${RED}✗ FAIL${NC} - Failed to add minimal recipe (HTTP $http_code)"
fi
echo ""

# Test 6: Invalid JSON
echo "Test 6: Testing with invalid JSON..."
response=$(curl -s -o /dev/null -w "%{http_code}" -X POST "$BASE_URL/receipe/add" \
  -H "Content-Type: application/json" \
  -d '{invalid json}')
if [ $response -eq 400 ]; then
    echo -e "${GREEN}✓ PASS${NC} - Correctly rejected invalid JSON (HTTP 400)"
else
    echo -e "${RED}✗ FAIL${NC} - Unexpected response for invalid JSON (HTTP $response)"
fi
echo ""

echo "========================================="
echo "Testing Complete"
echo "========================================="
