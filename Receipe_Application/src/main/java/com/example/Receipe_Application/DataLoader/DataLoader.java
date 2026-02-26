package com.example.Receipe_Application.DataLoader;

import com.example.Receipe_Application.Model.Receipe;
import com.example.Receipe_Application.Repository.ReceipeRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

@Component
public class DataLoader {

       @Autowired
       private ReceipeRepository repo;
       public void extract(){
           ObjectMapper map = new ObjectMapper();
           List<Receipe>list = new ArrayList<>();
           try {
               JsonNode root =
                       map.readTree(new ClassPathResource("/Receipe.json").getFile());
               Iterator<Map.Entry<String,JsonNode>>Total_fields = root.fields();
               while(Total_fields.hasNext()){
                   Map.Entry<String,JsonNode> field = Total_fields.next();
                   JsonNode value = field.getValue();
                   Receipe r = new Receipe();
                   
                   if(value.has("title")) r.setTitle(value.get("title").asText());
                   if(value.has("cuisine")) r.setCuisine(value.get("cuisine").asText());
                   if(value.has("rating")) r.setRating((float) value.get("rating").asDouble());
                   if(value.has("prep_time")) r.setPrepTime(value.get("prep_time").asInt());
                   if(value.has("cook_time")) r.setCookTime(value.get("cook_time").asInt());
                   if(value.has("total_time")) r.setTotalTime(value.get("total_time").asInt());
                   if(value.has("description")) r.setDescription(value.get("description").asText());
                   if(value.has("nutrients")) {
                       r.setNutrient(map.convertValue(value.get("nutrients"), Map.class));
                   }
                   if(value.has("serves")) r.setServes(value.get("serves").asText());
                   
                   list.add(r);

               }
               repo.saveAll(list);
               System.out.println("Data inserted successfully");
           }
           catch (Exception e){
               e.printStackTrace();
           }

       }

}
