package com.amani.real_estate_leads_api.dto;

import com.amani.real_estate_leads_api.enums.LeadStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateLeadRequest {

    private LeadStatus status;
    private String notes;
}