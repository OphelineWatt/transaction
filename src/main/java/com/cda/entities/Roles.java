package com.cda.entities;

import ch.qos.logback.core.net.server.Client;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "roles")
@Getter
@Setter
public class Roles {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_roles")
    private Integer id;

    @Column(nullable = false)
    private String name;

    //Lazy permet de ne pas charger les roles tant qu'on en a pas besoin
    @OneToMany(mappedBy = "role", targetEntity = Users.class, fetch=FetchType.LAZY)
    private Users user;
    
}
