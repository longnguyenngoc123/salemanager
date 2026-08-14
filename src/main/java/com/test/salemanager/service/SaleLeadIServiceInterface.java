package com.test.salemanager.service;

import com.test.salemanager.dto.ActivitiesRequestDTO;
import com.test.salemanager.dto.ActivitiesResponseDTO;
import com.test.salemanager.dto.SaleLeadRequestDTO;
import com.test.salemanager.dto.SaleLeadResponseDTO;
import com.test.salemanager.entity.SaleLead;

import java.util.List;

public interface SaleLeadIServiceInterface {
    SaleLeadResponseDTO createLead(SaleLeadRequestDTO request);
    List<SaleLeadResponseDTO> getAllLeads();
    SaleLeadResponseDTO getLeadById(Long id);
    ActivitiesResponseDTO addActivity(Long leadId, ActivitiesRequestDTO request);
}
