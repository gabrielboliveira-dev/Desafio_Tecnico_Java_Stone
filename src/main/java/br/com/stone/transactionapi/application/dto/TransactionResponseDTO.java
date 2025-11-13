package br.com.stone.transactionapi.application.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class TransactionResponseDTO {
    private UUID id;
    private BigDecimal amount;
    private String description;
    private String cardholderName;
    private LocalDateTime createdAt;
}