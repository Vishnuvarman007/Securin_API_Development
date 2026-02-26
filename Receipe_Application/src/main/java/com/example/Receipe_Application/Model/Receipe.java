package com.example.Receipe_Application.Model;

import com.example.Receipe_Application.Converter.JsonConverter;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.Map;

@Entity
@NoArgsConstructor
public class Receipe{
    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private int receipeid;
    private String title;
    private String cuisine;
    private float rating;

    @JsonProperty("prep_time")
    @Column(name = "preptime")
    private Integer prepTime;

    @JsonProperty("cook_time")
    @Column(name = "cooktime")
    private Integer cookTime;

    @JsonProperty("total_time")
    @Column(name = "totaltime")
    private Integer totalTime;
    @Column(columnDefinition="TEXT")
    private String description;
    
    @Convert(converter = JsonConverter.class)
    @Column(columnDefinition="json")
    private Map<String, Object> nutrient;
    
    private String serves;
    @PrePersist
    @PreUpdate
    public void calculateTotalTime() {
        if (prepTime != null && cookTime != null) {
            this.totalTime = prepTime + cookTime;
        }
    }

    public int getReceipeid() {
        return receipeid;
    }
    public void setReceipeid(int receipeid) {
        this.receipeid = receipeid;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getCuisine() {
        return cuisine;
    }
    public void setCuisine(String cuisine) {
        this.cuisine = cuisine;
    }
    public float getRating() {
        return rating;
    }
    public void setRating(float rating) {
        this.rating = rating;
    }

    public Integer getPrepTime() {
        return prepTime;
    }
    public void setPrepTime(Integer prep_time) {
        this.prepTime = prep_time;
    }

    public Integer getCookTime() {
        return cookTime;
    }

    public void setCookTime(Integer cook_time) {
        this.cookTime = cook_time;
    }

    public Integer getTotalTime() {
        return totalTime;
    }

    public void setTotalTime(Integer total_time) {
        this.totalTime = total_time;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public Map<String, Object> getNutrient() {
        return nutrient;
    }
    public void setNutrient(Map<String, Object> nutrient) {
        this.nutrient = nutrient;
    }
    public String getServes() {
        return serves;
    }
    public void setServes(String serves) {
        this.serves = serves;
    }



}