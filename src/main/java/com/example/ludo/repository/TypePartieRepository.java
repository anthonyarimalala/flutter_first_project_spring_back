package com.example.ludo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ludo.entity.TypePartie;

public interface TypePartieRepository extends JpaRepository<TypePartie, Long>{
    
}
