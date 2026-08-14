package com.test.salemanager.service;

import com.test.salemanager.dto.ActivitiesRequestDTO;
import com.test.salemanager.dto.ActivitiesResponseDTO;
import com.test.salemanager.dto.SaleLeadRequestDTO;
import com.test.salemanager.dto.SaleLeadResponseDTO;
import com.test.salemanager.entity.Activities;
import com.test.salemanager.entity.SaleLead;
import com.test.salemanager.exception.ResourceNotFoundException;
import com.test.salemanager.repository.ActivitiesRepository;
import com.test.salemanager.repository.SaleLeadRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class SaleLeadServiceImpl implements SaleLeadIServiceInterface {
    private final SaleLeadRepository saleLeadRepository;
    private final ActivitiesRepository activityRepository;

    public SaleLeadResponseDTO createLead(SaleLeadRequestDTO request) {
        log.info("Creating new sale lead for customer: {}", request.getCustomerName());
        SaleLead lead = new SaleLead();
        lead.setCustomerName(request.getCustomerName());
        lead.setEmail(request.getEmail());
        if (request.getStatus() != null && !request.getStatus().isBlank()) {
            lead.setStatus(request.getStatus());
        }
        return fromEntitySaleLead(saleLeadRepository.save(lead));
    }

    public List<SaleLeadResponseDTO> getAllLeads() {
        return saleLeadRepository.findAll().stream()
                .map(this::fromEntitySaleLead)
                .toList();
    }

    public SaleLeadResponseDTO getLeadById(Long id) {
        log.info("Fetching lead details for ID: {}", id);
        return fromEntitySaleLead(saleLeadRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Lead lookup failed - ID not found: {}", id);
                    return new ResourceNotFoundException("Lead not found with id: " + id);
                }));
    }

    public ActivitiesResponseDTO addActivity(Long leadId, ActivitiesRequestDTO request) {
        log.info("Adding new activity log to lead ID: {}", leadId);
        SaleLead lead = saleLeadRepository.findById(leadId)
                .orElseThrow(() -> {
                    log.warn("Lead lookup failed - ID not found: {}", leadId);
                    return new ResourceNotFoundException("Lead not found with id: " + leadId);
                });
        Activities activity = new Activities();
        activity.setNote(request.getNote());
        activity.setSaleLead(lead);

        return fromEntityActivities(activityRepository.save(activity));
    }

    private SaleLeadResponseDTO fromEntitySaleLead(SaleLead saleLead) {
        List<ActivitiesResponseDTO> activityDTOs = saleLead.getActivities() == null
                ? List.of()
                : saleLead.getActivities().stream()
                .map(this::fromEntityActivities)
                .toList();

        return SaleLeadResponseDTO.builder()
                .id(saleLead.getId())
                .customerName(saleLead.getCustomerName())
                .email(saleLead.getEmail())
                .status(saleLead.getStatus())
                .activities(activityDTOs)
                .build();
    }

    private ActivitiesResponseDTO fromEntityActivities(Activities activities) {
        return ActivitiesResponseDTO.builder()
                .id(activities.getId())
                .note(activities.getNote())
                .timestamp(activities.getTimestamp())
                .build();
    }
}
