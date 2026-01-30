package com.cda.dtos;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;


public record TransactionsResponseDTO(
    Integer id,
    BigDecimal amount,
    String type,      
    String category,  
    Date date,
    String status,
    Timestamp createdAt
) {}

