
package com.amani.real_estate_leads_api.dto;

import com.amani.real_estate_leads_api.enums.LeadSource;
import com.amani.real_estate_leads_api.enums.LeadStatus;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.Instant;


@Getter
@Builder
public class LeadResponse {

    private Long id;
    private String name;
    private String phone;
    private String email;
    private LeadSource source;
    private BigDecimal budget;
    private String lookingFor;
    private LeadStatus status;
    private String notes;
    private Instant createdAt;
    private Instant updatedAt;
}

