package com.example.Receipe_Application.Service;

import com.example.Receipe_Application.DataLoader.DataLoader;
import com.example.Receipe_Application.Model.Receipe;
import com.example.Receipe_Application.Repository.ReceipeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReceipeService {
    @Autowired
    DataLoader loader;

    @Autowired
    ReceipeRepository repo;

    public void loadjsonData(){
        loader.extract();
    }
    public Page<Receipe> TopReceipes(Pageable page){
        return repo.TopReceipes(page);
    }
    
    public Receipe addReceipe(Receipe receipe){

        return repo.save(receipe);
    }
}
