package com.amplinova.crm.service;

import com.amplinova.crm.dto.leadhistory.LeadHistoryRequest;
import com.amplinova.crm.dto.leadhistory.LeadHistoryResponse;

import java.util.List;

public interface LeadHistoryService {

    // Add one history row for a lead
    void addHistory(Long leadId, LeadHistoryRequest request);

    // Get all history rows for a lead
    List<LeadHistoryResponse> getHistoryForLead(Long leadId);

    //get history for a lead by id
    LeadHistoryResponse getHistoryById(Long historyId);

}
