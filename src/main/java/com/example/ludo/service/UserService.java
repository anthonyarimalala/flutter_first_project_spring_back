package com.example.ludo.service;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.example.ludo.entity.User;

@Service
public class UserService {

    public User getAuthenticatedUser() {
        return (User) SecurityContextHolder .getContext()
            .getAuthentication()
            .getPrincipal();
    }

    public Long getAuthenticatedUserId() {
        return getAuthenticatedUser().getId();
    }
}