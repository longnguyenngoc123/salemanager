package com.test.salemanager.controller;

import com.test.salemanager.dto.ActivitiesRequestDTO;
import com.test.salemanager.dto.ActivitiesResponseDTO;
import com.test.salemanager.dto.SaleLeadRequestDTO;
import com.test.salemanager.dto.SaleLeadResponseDTO;
import com.test.salemanager.service.SaleLeadIServiceInterface;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/leads")
@Tag(name = "Sale Lead Management", description = "Endpoints for managing sales leads and activity")
public class SaleLeadController {

    private final SaleLeadIServiceInterface saleLeadIServiceInterface;

    @Operation(summary = "Create a new sales lead", description = "Add a new lead inquiry in the system.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Sale Lead created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid payload (validation failed)")
    })
    @PostMapping
    public ResponseEntity<SaleLeadResponseDTO> createLead(@Valid @RequestBody SaleLeadRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(saleLeadIServiceInterface.createLead(request));
    }

    @Operation(summary = "Get all leads", description = "Retrieves a list of all sales leads in lead inbox.")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved leads")
    @GetMapping
    public ResponseEntity<List<SaleLeadResponseDTO>> getAllLeads() {
        return ResponseEntity.ok(saleLeadIServiceInterface.getAllLeads());
    }

    @Operation(summary = "Get lead details by ID", description = "Retrieves full details and activity history for a specific lead.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lead found"),
            @ApiResponse(responseCode = "404", description = "Lead not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<SaleLeadResponseDTO> getLeadById(@PathVariable Long id) {
        return ResponseEntity.ok(saleLeadIServiceInterface.getLeadById(id));
    }

    @Operation(summary = "Log follow-up activity", description = "Appends a new immutable activity log entry to a sales lead.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Activity logged successfully"),
            @ApiResponse(responseCode = "404", description = "Lead not found"),
            @ApiResponse(responseCode = "400", description = "Invalid activity request payload")
    })
    @PostMapping("/{id}/activities")
    public ResponseEntity<ActivitiesResponseDTO> addActivity(
            @PathVariable Long id,
            @Valid @RequestBody ActivitiesRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(saleLeadIServiceInterface.addActivity(id, request));
    }
}
