package br.com.stone.transactionapi.application.service;

import br.com.stone.transactionapi.application.dto.TransactionRequestDTO;
import br.com.stone.transactionapi.application.dto.TransactionResponseDTO;
import br.com.stone.transactionapi.domain.entity.Transaction;
import br.com.stone.transactionapi.domain.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository repository;

    @Transactional
    public TransactionResponseDTO create(TransactionRequestDTO dto) {
        Transaction entity = new Transaction();
        entity.setAmount(dto.getAmount());
        entity.setDescription(dto.getDescription());
        entity.setCardholderName(dto.getCardholderName());
        Transaction saved = repository.save(entity);
        return mapToDTO(saved);
    }

    private TransactionResponseDTO mapToDTO(Transaction entity) {
        TransactionResponseDTO response = new TransactionResponseDTO();
        response.setId(entity.getId());
        response.setAmount(entity.getAmount());
        response.setDescription(entity.getDescription());
        response.setCardholderName(entity.getCardholderName());
        response.setCreatedAt(entity.getCreatedAt());
        return response;
    }
}