package com.cda.dtos;

public record UsersResponseDTO(
    Integer idUser,
    String name,
    String email,
    String role,
    boolean active
) {}