package br.com.stone.transactionapi.application.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class TransactionRequestDTO {

    @NotNull(message = "O valor da transação é obrigatório")
    @Positive(message = "O valor da transação deve ser positivo")
    private BigDecimal amount;

    @NotBlank(message = "A descrição é obrigatória")
    @Size(min = 3, max = 100, message = "A descrição deve ter entre 3 e 100 caracteres")
    private String description;

    @NotBlank(message = "O nome do portador é obrigatório")
    @Size(max = 50, message = "O nome do portador deve ter no máximo 50 caracteres")
    private String cardholderName;
}