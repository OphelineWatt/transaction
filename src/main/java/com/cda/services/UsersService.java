package com.cda.services;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.cda.dtos.UsersRequestDTO;
import com.cda.dtos.UsersResponseDTO;
import com.cda.entities.Roles;
import com.cda.entities.Users;
import com.cda.enums.UsersRoles;
import com.cda.mappers.UsersMapper;
import com.cda.repositories.RolesRepository;
import com.cda.repositories.UsersRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UsersService {
    private final UsersRepository usersRepository;
    private final UsersMapper usersMapper;
    private final RolesRepository rolesRepository;

    public Users createUser(UsersRequestDTO userDto) {
        if (usersRepository.findByEmail(userDto.getEmail()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email déjà utilisé");
        }
        
        try {
            UsersRoles.valueOf(userDto.getRole());
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Rôle invalide");
        }
        
        Users newUser = usersMapper.toEntity(userDto);
        Roles role = rolesRepository.findByName(userDto.getRole())
        .orElseThrow(() -> new RuntimeException("Rôle non trouvé"));

        newUser.setRole(role);
        return usersRepository.save(newUser);
    }

    public void updateUser(Integer id, UsersRequestDTO userDto) {
        Users userToUpdate = usersMapper.toEntity(userDto);
        userToUpdate.setIdUser(id); 
        
        Roles role = rolesRepository.findByName(userDto.getRole())
        .orElseThrow(() -> new RuntimeException("Rôle non trouvé"));

        userToUpdate.setRole(role);
        usersRepository.save(userToUpdate);
    }

    public void disableUser(Integer id) {
        Users user = usersRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        user.setActive(false);
        usersRepository.save(user);
    }

    public List<UsersResponseDTO> listUsers(Roles role, Boolean isActive) {
        if (role != null && isActive != null) return usersMapper.toDtos(usersRepository.findByRoleAndActive(role, isActive));
        if (role != null) return usersMapper.toDtos(usersRepository.findByRole(role));
        if (isActive != null) return usersMapper.toDtos(usersRepository.findByActive(isActive));
        return usersMapper.toDtos(usersRepository.findAll());
    }
}
