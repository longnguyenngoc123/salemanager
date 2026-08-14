package com.test.salemanager.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SaleLeadRequestDTO {

    @Schema(description = "Customer's full name", example = "Joe")
    @NotBlank(message = "Customer name cannot be blank")
    String customerName;

    @Schema(description = "Customer email address", example = "joe@mail.com")
    @NotBlank(message = "Customer email cannot be blank")
    String email;

    String status;

}
