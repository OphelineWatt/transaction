package com.cda.mappers;

import java.security.Timestamp;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.cda.dtos.TransactionsRequestDTO;
import com.cda.dtos.TransactionsResponseDTO;
import com.cda.entities.Transactions;

@Mapper(componentModel= "spring")
public interface TransactionsMapper {

    @Mapping(target = "createdAt", expression = "java(new java.sql.Timestamp(System.currentTimeMillis()))")
    @Mapping(target = "date", source = "date", dateFormat = "dd/MM/yyyy") // Format FR
    Transactions toEntity(TransactionsRequestDTO dto);

    TransactionsResponseDTO toDto(Transactions transaction);
    
    List<TransactionsResponseDTO> toDtos(List<Transactions> transactions);

}
