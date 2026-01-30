package com.cda.services;

import java.math.BigDecimal;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.cda.dtos.TransactionsRequestDTO;
import com.cda.dtos.TransactionsResponseDTO;
import com.cda.dtos.ValidationTransactionRequestDTO;
import com.cda.entities.Roles;
import com.cda.entities.Transactions;
import com.cda.entities.Users;
import com.cda.enums.TransactionCategory;
import com.cda.enums.TransactionStatus;
import com.cda.enums.TransactionType;
import com.cda.enums.UsersRoles;
import com.cda.mappers.TransactionsMapper;
import com.cda.mappers.UsersMapper;
import com.cda.repositories.TransactionsRepository;
import com.cda.repositories.UsersRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TransactionsService {
    private final TransactionsRepository transactionRepository;
    private final UsersRepository usersRepository;
    private final TransactionsMapper transactionsMapper;

    public Transactions create(TransactionsRequestDTO tx) {
        if (tx.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Le montant doit être supérieur à 0");
        }

        try {
            TransactionType.valueOf(tx.getType());
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Type de transaction invalide");
        }

        try {
            TransactionCategory.valueOf(tx.getCategory());
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Catégorie de transaction invalide");
        }

        
        Users user = usersRepository.findById(tx.getIdUser())
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Utilisateur introuvable"));
        Transactions newTransaction = transactionsMapper.toEntity(tx);
        newTransaction.setUser(user);
        return transactionRepository.save(newTransaction);
    }

    public void update(Integer idTransac, TransactionsRequestDTO details) {
        Transactions transactionToUpdate = transactionsMapper.toEntity(details);
        transactionToUpdate.setId(idTransac);
        
        try {
            TransactionType.valueOf(details.getType());
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Type de transaction invalide");
        }

        try {
            TransactionCategory.valueOf(details.getCategory());
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Catégorie de transaction invalide");
        }
        
          Users user = usersRepository.findById(details.getIdUser())
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Utilisateur introuvable"));
        transactionToUpdate.setUser(user);
        transactionRepository.save(transactionToUpdate);
    }

    public TransactionsResponseDTO validate(Integer id, ValidationTransactionRequestDTO request) {
        Transactions tx = transactionRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        Users user = usersRepository.findById(request.userId())
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Validateur introuvable"));

        switch (tx.getStatus()) {
            case EN_ATTENTE:
                if (!user.getRole().getName().equals("MANAGER") && !user.getRole().getName().equals("ADMIN")) 
                    throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Seul un Manager ou Admin peut valider");
                tx.setStatus(TransactionStatus.VALIDEE);
                break;
            case VALIDEE:
                if (!user.getRole().getName().equals("ADMIN")) 
                    throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Seul l'Admin peut finaliser");
                tx.setStatus(TransactionStatus.FINALISEE);
                break;
            default:
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Transaction déjà finalisée");
        }
        transactionsMapper.toDto(tx);
        transactionRepository.save(tx);
        return transactionsMapper.toDto(tx);
    }

    public List<TransactionsResponseDTO> getAll(TransactionType type, TransactionCategory category, LocalDate start, LocalDate end) {
        if (start != null && end != null) return transactionsMapper.toDtos(transactionRepository.findByDateBetween(start, end));
        if (type != null && category == null) return transactionsMapper.toDtos(transactionRepository.findByType(type));
        if (category != null && type == null) return transactionsMapper.toDtos(transactionRepository.findByCategory(category));
        if (type != null && category != null) return transactionsMapper.toDtos(transactionRepository.findByTypeAndCategory(type, category));
        return transactionsMapper.toDtos(transactionRepository.findAll());
    }

    public void delete(Integer id) {
        if (!transactionRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Transaction introuvable avec l'id : " + id);
        }
        transactionRepository.deleteById(id);
}
}
