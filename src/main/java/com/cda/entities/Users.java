package com.cda.entities;

import java.sql.Timestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "users")
@Getter
@Setter
public class Users {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idUser;

    @Column(nullable = false, length = 100)
    private String name;
    
    @Column(nullable = false, unique = true, length = 150)
    private String email;

    @Column(nullable = false, length = 255)
    private String password;

    private Boolean active;

    private Timestamp createdAt;

    //EAGER permet de charger les users en meme temps que les roles
    @JoinColumn(name = "role_id", referencedColumnName = "id_roles", nullable = false)
    @ManyToOne(fetch = FetchType.EAGER)
    private Roles role;

    @OneToMany(mappedBy = "user", targetEntity = Transactions.class, fetch=FetchType.LAZY)
    private Transactions transactions;

        

    
}
