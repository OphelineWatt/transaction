package com.cda.dtos;

import lombok.Getter;

@Getter
public class UsersRequestDTO{
    private String name;
    private String email;
    private String role;
    private String password;
}
