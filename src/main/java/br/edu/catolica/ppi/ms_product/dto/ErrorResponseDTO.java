package br.edu.catolica.ppi.ms_product.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class ErrorResponseDTO {
    private String apiPath;
    private String errorMessage;
    private Integer errorStatusCode;
    private LocalDateTime localDateTime;
}

