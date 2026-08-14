package com.test.salemanager.exception.dto;

import lombok.*;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@Builder
@Data
public class ExceptionResponseDTO {
    private HttpStatus status;
    private String message;
    private LocalDateTime timestamp;
}
