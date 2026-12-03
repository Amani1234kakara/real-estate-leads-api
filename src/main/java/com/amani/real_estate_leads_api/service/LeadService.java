package com.amani.real_estate_leads_api.service;

import com.amani.real_estate_leads_api.dto.CreateLeadRequest;
import com.amani.real_estate_leads_api.dto.LeadResponse;
import com.amani.real_estate_leads_api.dto.UpdateLeadRequest;
import com.amani.real_estate_leads_api.entity.Lead;
import com.amani.real_estate_leads_api.enums.LeadSource;
import com.amani.real_estate_leads_api.enums.LeadStatus;
import com.amani.real_estate_leads_api.repository.LeadRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;



@Service
public class LeadService {

    private final LeadRepository leadRepository;

    public LeadService(LeadRepository leadRepository) {
        this.leadRepository = leadRepository;
    }

    public LeadResponse createLead(CreateLeadRequest request) {


        String phone = request.getPhone().replaceAll("[^0-9]", "");

        if (phone.length() == 11 && phone.startsWith("1")) {
            phone = phone.substring(1);
        }

        if (phone.length() != 10
                || phone.charAt(0) < '2'
                || phone.charAt(3) < '2') {
            throw new IllegalArgumentException("Invalid Canadian phone number");
        }

        phone = "+1" + phone;

        if (leadRepository.existsByPhone(phone)) {
            throw new IllegalArgumentException("Phone number already exists");
        }


        Lead lead = new Lead();
        lead.setName(request.getName());
        lead.setPhone(phone);
        lead.setEmail(request.getEmail());
        lead.setSource(request.getSource());
        lead.setBudget(request.getBudget());
        lead.setLookingFor(request.getLookingFor());
        lead.setNotes(request.getNotes());

        Lead savedLead = leadRepository.save(lead);

        return LeadResponse.builder()
                .id(savedLead.getId())
                .name(savedLead.getName())
                .phone(savedLead.getPhone())
                .email(savedLead.getEmail())
                .source(savedLead.getSource())
                .budget(savedLead.getBudget())
                .lookingFor(savedLead.getLookingFor())
                .status(savedLead.getStatus())
                .notes(savedLead.getNotes())
                .createdAt(savedLead.getCreatedAt())
                .updatedAt(savedLead.getUpdatedAt())
                .build();
    }

    public Page<LeadResponse> getAllLeads(
            LeadStatus status,
            LeadSource source,
            Pageable pageable) {

        Page<Lead> leads;

        if (status != null && source != null) {
            leads = leadRepository.findByStatusAndSource(status, source, pageable);
        } else if (status != null) {
            leads = leadRepository.findByStatus(status, pageable);
        } else if (source != null) {
            leads = leadRepository.findBySource(source, pageable);
        } else {
            leads = leadRepository.findAll(pageable);
        }

        return leads.map(lead -> LeadResponse.builder()
                .id(lead.getId())
                .name(lead.getName())
                .phone(lead.getPhone())
                .email(lead.getEmail())
                .source(lead.getSource())
                .budget(lead.getBudget())
                .lookingFor(lead.getLookingFor())
                .status(lead.getStatus())
                .notes(lead.getNotes())
                .createdAt(lead.getCreatedAt())
                .updatedAt(lead.getUpdatedAt())
                .build());
    }

    public LeadResponse getLeadById(Long id) {

        Lead lead = leadRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lead not found"));

        return LeadResponse.builder()
                .id(lead.getId())
                .name(lead.getName())
                .phone(lead.getPhone())
                .email(lead.getEmail())
                .source(lead.getSource())
                .budget(lead.getBudget())
                .lookingFor(lead.getLookingFor())
                .status(lead.getStatus())
                .notes(lead.getNotes())
                .createdAt(lead.getCreatedAt())
                .updatedAt(lead.getUpdatedAt())
                .build();
    }

    public LeadResponse updateLead(Long id, UpdateLeadRequest request) {

        Lead lead = leadRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lead not found"));

        if (request.getStatus() == null &&
                (request.getNotes() == null || request.getNotes().isBlank())) {
            throw new IllegalArgumentException("At least one field is required");
        }

        if (request.getStatus() != null) {
            if (!lead.getStatus().canMoveTo(request.getStatus())) {
                throw new IllegalArgumentException(
                        "Invalid status transition: " + lead.getStatus()
                                + " to " + request.getStatus()
                );
            }
            lead.setStatus(request.getStatus());
        }

        if (request.getNotes() != null && !request.getNotes().isBlank()) {
            String existingNotes = lead.getNotes();

            if (existingNotes == null || existingNotes.isBlank()) {
                lead.setNotes(request.getNotes().trim());
            } else {
                lead.setNotes(existingNotes + "\n" + request.getNotes().trim());
            }
        }

        Lead updatedLead = leadRepository.save(lead);

        return LeadResponse.builder()
                .id(updatedLead.getId())
                .name(updatedLead.getName())
                .phone(updatedLead.getPhone())
                .email(updatedLead.getEmail())
                .source(updatedLead.getSource())
                .budget(updatedLead.getBudget())
                .lookingFor(updatedLead.getLookingFor())
                .status(updatedLead.getStatus())
                .notes(updatedLead.getNotes())
                .createdAt(updatedLead.getCreatedAt())
                .updatedAt(updatedLead.getUpdatedAt())
                .build();
    }

}