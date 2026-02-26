package com.example.Receipe_Application.Repository;

import com.example.Receipe_Application.Model.Receipe;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public  interface ReceipeRepository extends JpaRepository<Receipe, Long> {

    @Query("select r from Receipe r order by r.rating DESC")
    Page<Receipe> TopReceipes(Pageable pageable);

}
