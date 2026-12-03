
package com.amani.real_estate_leads_api.repository;

import com.amani.real_estate_leads_api.entity.Lead;
import com.amani.real_estate_leads_api.enums.LeadStatus;
import com.amani.real_estate_leads_api.enums.LeadSource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LeadRepository extends JpaRepository<Lead, Long> {

    Page<Lead> findByStatusAndSource(
            LeadStatus status, LeadSource source, Pageable pageable);

    Page<Lead> findByStatus(
            LeadStatus status, Pageable pageable);

    Page<Lead> findBySource(
            LeadSource source, Pageable pageable);

    boolean existsByPhone(String phone);
}

