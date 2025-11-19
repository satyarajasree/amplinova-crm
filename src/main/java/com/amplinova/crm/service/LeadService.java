package com.amplinova.crm.service;

import com.amplinova.crm.dto.leads.LeadRequest;
import com.amplinova.crm.dto.leads.LeadResponse;

import java.util.List;

public interface LeadService {

    void createLead(LeadRequest request);

    List<LeadResponse> getAllLeads();

    LeadResponse getLead(Long id);

    void updateLead(Long id, LeadRequest request);

    void deleteLead(Long id);
}
