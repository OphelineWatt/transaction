package com.cda.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cda.entities.Roles;
import com.cda.entities.Users;

@Repository
public interface UsersRepository extends JpaRepository<Users, Integer> {
    Optional<Users> findByEmail(String email);
    List<Users> findByRoleAndActive(Roles role, boolean active);
    List<Users> findByRole(Roles role);
    List<Users> findByActive(boolean active);
}
