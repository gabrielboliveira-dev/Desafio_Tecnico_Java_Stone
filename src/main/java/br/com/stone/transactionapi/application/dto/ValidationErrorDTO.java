package br.com.stone.transactionapi.application.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.List;

@Data @AllArgsConstructor
public class ValidationErrorDTO {
    private int status;
    private String message;
    private List<FieldErrorDTO> errors;

    @Data @AllArgsConstructor
    public static class FieldErrorDTO {
        private String field;
        private String error;
    }
}