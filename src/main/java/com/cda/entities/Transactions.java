package com.cda.entities;

import java.sql.Date;
import java.sql.Timestamp;

import com.cda.enums.TransactionCategory;
import com.cda.enums.TransactionStatus;
import com.cda.enums.TransactionType;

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
@Table(name = "transactions")
@Getter
@Setter
public class Transactions {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private Double amount;

    @Column(nullable = false)
    private TransactionType type;
    
    @Column(nullable = false)
    private TransactionCategory category;
    
    @Column(nullable = false)
    private Date date;
    
    private TransactionStatus status;
    private Timestamp createdAt;
    
    @JoinColumn(name = "user_id", referencedColumnName = "idUser", nullable = false)
    @ManyToOne(fetch = FetchType.EAGER)
    private Users user;

    



        

    
}
