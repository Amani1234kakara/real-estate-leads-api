package com.amani.real_estate_leads_api.controller;

import com.amani.real_estate_leads_api.dto.CreateLeadRequest;
import com.amani.real_estate_leads_api.dto.LeadResponse;
import com.amani.real_estate_leads_api.dto.UpdateLeadRequest;
import com.amani.real_estate_leads_api.enums.LeadSource;
import com.amani.real_estate_leads_api.enums.LeadStatus;
import com.amani.real_estate_leads_api.service.LeadService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/leads")
public class LeadController {

    private final LeadService leadService;

    public LeadController(LeadService leadService) {
        this.leadService = leadService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LeadResponse createLead(
            @Valid @RequestBody CreateLeadRequest request) {
        return leadService.createLead(request);
    }

    @GetMapping
    public Page<LeadResponse> getAllLeads(
            @RequestParam(required = false) LeadStatus status,
            @RequestParam(required = false) LeadSource source,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        if (page < 0) {
            throw new IllegalArgumentException(
                    "Page number must not be less than zero"
            );
        }

        if (size < 1) {
            throw new IllegalArgumentException(
                    "Page size must not be less than one"
            );
        }

        if (size > 100) {
            throw new IllegalArgumentException(
                    "Page size must not exceed 100"
            );
        }

        Pageable pageable = PageRequest.of(page, size);

        return leadService.getAllLeads(status, source, pageable);
    }

    @GetMapping("/{id}")
    public LeadResponse getLeadById(@PathVariable Long id) {
        return leadService.getLeadById(id);
    }

    @PatchMapping("/{id}")
    public LeadResponse updateLead(
            @PathVariable Long id,
            @RequestBody UpdateLeadRequest request) {
        return leadService.updateLead(id, request);
    }
}
