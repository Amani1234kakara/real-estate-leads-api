
package com.amani.real_estate_leads_api.service;

import com.amani.real_estate_leads_api.dto.CreateLeadRequest;
import com.amani.real_estate_leads_api.dto.UpdateLeadRequest;
import com.amani.real_estate_leads_api.entity.Lead;
import com.amani.real_estate_leads_api.enums.LeadSource;
import com.amani.real_estate_leads_api.enums.LeadStatus;
import com.amani.real_estate_leads_api.repository.LeadRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LeadServiceTest {

    @Mock
    private LeadRepository leadRepository;

    @InjectMocks
    private LeadService leadService;

    private Lead createSampleLead() {
        Lead lead = new Lead();
        lead.setId(1L);
        lead.setName("John Smith");
        lead.setPhone("+14165550123");
        lead.setEmail("john@example.com");
        lead.setSource(LeadSource.WEBSITE);
        lead.setBudget(new BigDecimal("500000"));
        lead.setStatus(LeadStatus.NEW);
        lead.setNotes("Interested in buying");
        return lead;
    }

    @Test
    void createLead_success() {
        CreateLeadRequest request = new CreateLeadRequest();
        request.setName("John Smith");
        request.setPhone("416-555-0198");
        request.setEmail("john@example.com");
        request.setSource(LeadSource.WEBSITE);
        request.setBudget(new BigDecimal("500000"));

        when(leadRepository.existsByPhone("+14165550198")).thenReturn(false);

        when(leadRepository.save(any(Lead.class))).thenAnswer(invocation -> {
            Lead lead = invocation.getArgument(0);
            lead.setId(1L);
            lead.setStatus(LeadStatus.NEW);
            return lead;
        });

        var response = leadService.createLead(request);

        assertEquals(1L, response.getId());
        assertEquals("+14165550198", response.getPhone());
        assertEquals(LeadStatus.NEW, response.getStatus());
        verify(leadRepository).save(any(Lead.class));
    }

    @Test
    void createLead_duplicatePhone_throwsException() {
        CreateLeadRequest request = new CreateLeadRequest();
        request.setPhone("4165550123");

        when(leadRepository.existsByPhone("+14165550123")).thenReturn(true);

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> leadService.createLead(request)
        );

        assertEquals("Phone number already exists", exception.getMessage());
        verify(leadRepository, never()).save(any());
    }

    @Test
    void createLead_invalidPhone_throwsException() {
        CreateLeadRequest request = new CreateLeadRequest();
        request.setPhone("12345");

        assertThrows(
                IllegalArgumentException.class,
                () -> leadService.createLead(request)
        );

        verify(leadRepository, never()).save(any());
    }

    @Test
    void getLeadById_success() {
        Lead lead = createSampleLead();

        when(leadRepository.findById(1L)).thenReturn(Optional.of(lead));

        var response = leadService.getLeadById(1L);

        assertEquals(1L, response.getId());
        assertEquals("John Smith", response.getName());
        assertEquals("+14165550123", response.getPhone());
    }

    @Test
    void getLeadById_notFound() {
        when(leadRepository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> leadService.getLeadById(99L)
        );

        assertEquals("Lead not found", exception.getMessage());
    }

    @Test
    void getAllLeads_success() {
        Lead lead = createSampleLead();
        PageRequest pageable = PageRequest.of(0, 10);

        Page<Lead> page = new PageImpl<>(List.of(lead), pageable, 1);

        when(leadRepository.findAll(pageable)).thenReturn(page);

        Page<?> response = leadService.getAllLeads(null, null, pageable);

        assertEquals(1, response.getTotalElements());
        assertEquals("John Smith", ((com.amani.real_estate_leads_api.dto.LeadResponse)
                response.getContent().get(0)).getName());
    }

    @Test
    void getAllLeads_filterByStatus() {
        Lead lead = createSampleLead();
        PageRequest pageable = PageRequest.of(0, 10);

        when(leadRepository.findByStatus(LeadStatus.NEW, pageable))
                .thenReturn(new PageImpl<>(List.of(lead)));

        Page<?> response = leadService.getAllLeads(
                LeadStatus.NEW, null, pageable
        );

        assertEquals(1, response.getTotalElements());
        verify(leadRepository).findByStatus(LeadStatus.NEW, pageable);
    }

    @Test
    void updateLead_statusAndNotes_success() {
        Lead lead = createSampleLead();

        UpdateLeadRequest request = new UpdateLeadRequest();
        request.setStatus(LeadStatus.CONTACTED);
        request.setNotes("Called customer");

        when(leadRepository.findById(1L)).thenReturn(Optional.of(lead));
        when(leadRepository.save(any(Lead.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        var response = leadService.updateLead(1L, request);

        assertEquals(LeadStatus.CONTACTED, response.getStatus());
        assertTrue(response.getNotes().contains("Called customer"));
        verify(leadRepository).save(lead);
    }

    @Test
    void updateLead_invalidStatusTransition_throwsException() {
        Lead lead = createSampleLead();

        UpdateLeadRequest request = new UpdateLeadRequest();
        request.setStatus(LeadStatus.NEW);

        lead.setStatus(LeadStatus.CONTACTED);

        when(leadRepository.findById(1L)).thenReturn(Optional.of(lead));

        assertThrows(
                IllegalArgumentException.class,
                () -> leadService.updateLead(1L, request)
        );

        verify(leadRepository, never()).save(any());
    }

    @Test
    void updateLead_emptyRequest_throwsException() {
        Lead lead = createSampleLead();
        UpdateLeadRequest request = new UpdateLeadRequest();

        when(leadRepository.findById(1L)).thenReturn(Optional.of(lead));

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> leadService.updateLead(1L, request)
        );

        assertEquals("At least one field is required", exception.getMessage());
        verify(leadRepository, never()).save(any());
    }
}
