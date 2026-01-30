package com.cda.mappers;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.cda.dtos.UsersRequestDTO;
import com.cda.dtos.UsersResponseDTO;
import com.cda.entities.Users;

@Mapper(componentModel= "spring")
public interface UsersMapper {

    @Mapping(target = "role", ignore = true)
    @Mapping(target = "createdAt", expression = "java(new java.sql.Timestamp(System.currentTimeMillis()))")
    Users toEntity(UsersRequestDTO dto);

    @Mapping(target = "role", source = "role.name") 
    UsersResponseDTO toDto(Users user);
    
    List<UsersResponseDTO> toDtos(List<Users> users);
}
