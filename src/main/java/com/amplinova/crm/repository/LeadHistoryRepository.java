package com.amplinova.crm.repository;

import com.amplinova.crm.entity.Lead;
import com.amplinova.crm.entity.LeadHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LeadHistoryRepository extends JpaRepository<LeadHistory, Long> {

    // get all history rows for one lead
    List<LeadHistory> findByLeadOrderByContactDateDesc(Lead lead);
}

