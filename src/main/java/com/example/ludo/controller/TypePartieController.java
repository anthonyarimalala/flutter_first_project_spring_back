package com.example.ludo.controller;

import org.springframework.web.bind.annotation.RestController;

import com.example.ludo.entity.TypePartie;
import com.example.ludo.entity.User;
import com.example.ludo.repository.TypePartieRepository;

import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;




@RestController
@RequestMapping("/api/game/type_parties")
public class TypePartieController {

    private final TypePartieRepository typePartieRepository;

    public TypePartieController(TypePartieRepository typePartieRepository) {
        this.typePartieRepository = typePartieRepository;
    }

    @GetMapping
    public List<TypePartie> getTypeParties() {
        return this.typePartieRepository.findAll();
    }

    @GetMapping("/my_id")
    public Long getUserId() {
        User user = (User) SecurityContextHolder.getContext()
        .getAuthentication()
        .getPrincipal();

        Long userId = user.getId();
        return userId;
    }
    
}
