package com.test.salemanager.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ActivitiesRequestDTO {

    @Schema(description = "Add note to the sale lead inquiry")
    @NotBlank(message = "Note cannot be blank")
    String note;
}
