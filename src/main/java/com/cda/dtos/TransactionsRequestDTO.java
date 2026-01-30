package com.cda.dtos;

import java.math.BigDecimal;

import lombok.Getter;

@Getter
public class TransactionsRequestDTO{
    private BigDecimal amount;
    private String type;
    private String date;
    private String category;
    private Integer idUser;
}
