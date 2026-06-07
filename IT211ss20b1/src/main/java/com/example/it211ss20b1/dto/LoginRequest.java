package com.example.it211ss20b1.dto;

import lombok.Data;

@Data
public class LoginRequest {

    private String username;

    private String password;
}