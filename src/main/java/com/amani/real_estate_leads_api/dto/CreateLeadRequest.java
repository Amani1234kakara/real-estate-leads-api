
package com.amani.real_estate_leads_api.dto;

import com.amani.real_estate_leads_api.enums.LeadSource;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class CreateLeadRequest {

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Phone is required")
    private String phone;

    @Email(message = "Please provide a valid email")
    private String email;

    @NotNull(message = "Lead source is required")
    private LeadSource source;

    @DecimalMin(value = "0.0", message = "Budget cannot be negative")
    private BigDecimal budget;

    private String lookingFor;

    private String notes;
}
