package com.cda.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.cda.entities.Roles;
import com.cda.entities.Users;
import com.cda.services.UsersService;
import com.cda.dtos.UsersRequestDTO;
import com.cda.dtos.UsersResponseDTO;

@RestController
@RequestMapping("/users")
public class UsersController {
    @Autowired
    private UsersService userService;

    @PostMapping
    public ResponseEntity<Integer> create(@RequestBody UsersRequestDTO userDto) {
        Users newUser = userService.createUser(userDto);
        return new ResponseEntity<>(newUser.getIdUser(), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> update(@PathVariable Integer id, @RequestBody UsersRequestDTO userDto) {
        userService.updateUser(id, userDto);
        return ResponseEntity.ok("Utilisateur mis à jour avec succès");
    }

    @PatchMapping("/{id}/disable")
    public ResponseEntity<Void> disable(@PathVariable Integer id) {
        userService.disableUser(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<UsersResponseDTO>> list(
            @RequestParam(required = false) Roles role,
            @RequestParam(required = false) Boolean active) {
        return ResponseEntity.ok(userService.listUsers(role, active));
    }
}
