package com.example.Receipe_Application.Controller;

import com.example.Receipe_Application.Model.Receipe;
import com.example.Receipe_Application.Service.ReceipeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

@RequestMapping("/receipe")
public class ReceipeController {

    @Autowired
    ReceipeService service;
    @GetMapping("/load")
    public void loadjson(){
        service.loadjsonData();
    }
    @GetMapping("/top")
    public Page<Receipe> TopReceipes(
            @RequestParam(defaultValue = "5") int limit){
        Sort sort = Sort.by(Sort.Direction.DESC, "rating");
        Pageable pageable = PageRequest.of(0, limit, sort);
        return service.TopReceipes(pageable);
    }

    @PostMapping("/add")
    public Receipe addreceipe(@RequestBody Receipe r){
        System.out.println(r.getCookTime());
        System.out.println(r.getPrepTime());
        return service.addReceipe(r);
    }

}
