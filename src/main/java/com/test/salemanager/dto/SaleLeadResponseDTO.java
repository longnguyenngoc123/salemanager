package com.test.salemanager.dto;

import com.test.salemanager.entity.Activities;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SaleLeadResponseDTO {
    private Long id;
    private String customerName;
    private String email;
    private String status;
    private List<ActivitiesResponseDTO> activities;
}
