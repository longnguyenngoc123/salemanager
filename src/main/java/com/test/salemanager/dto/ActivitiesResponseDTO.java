package com.test.salemanager.dto;

import com.test.salemanager.entity.SaleLead;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ActivitiesResponseDTO {

    private Long id;
    private String note;
    private LocalDateTime timestamp;
}
