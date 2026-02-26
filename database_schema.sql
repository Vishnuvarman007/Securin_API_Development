
CREATE DATABASE IF NOT EXISTS receipedb;
USE receipedb;

CREATE TABLE IF NOT EXISTS receipe (
    receipeid INT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(255) NOT NULL,
    cuisine VARCHAR(255),
    rating FLOAT DEFAULT 0.0,
    preptime INT,
    cooktime INT,
    totaltime INT,
    description TEXT,
    nutrient JSON,
    serves VARCHAR(50),
    INDEX idx_rating (rating),
    INDEX idx_cuisine (cuisine)
);

CREATE TABLE IF NOT EXISTS receipe_seq (
    next_val BIGINT
);


INSERT INTO receipe_seq (next_val) VALUES (1);


INSERT INTO receipe (title, cuisine, rating, preptime, cooktime, totaltime, description, serves) VALUES
('Amish Blackberry and Strawberry Baked Oatmeal', 'Amish and Mennonite Recipes', 5.0, 10, 40, 50, 'A delicious baked oatmeal recipe', '4-6'),
('Classic Chocolate Cake', 'Dessert', 4.8, 20, 35, 55, 'Rich and moist chocolate cake', '8'),
('Vegetable Stir Fry', 'Asian', 4.5, 15, 10, 25, 'Quick and healthy stir fry', '4');
