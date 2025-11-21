
package com.amplinova.crm.controller;

import com.amplinova.crm.dto.leadhistory.LeadHistoryRequest;
import com.amplinova.crm.dto.leadhistory.LeadHistoryResponse;
import com.amplinova.crm.service.LeadHistoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/leads/{leadId}/history")
@RequiredArgsConstructor
public class LeadHistoryController {

    private final LeadHistoryService leadHistoryService;

    // Add a history row for a lead
    @PostMapping
    public ResponseEntity<Void> addHistory(@PathVariable Long leadId,
                                           @RequestBody LeadHistoryRequest request) {
        leadHistoryService.addHistory(leadId, request);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    // Get all history rows for a lead
    @GetMapping
    public ResponseEntity<List<LeadHistoryResponse>> getHistory(@PathVariable Long leadId) {
        List<LeadHistoryResponse> history = leadHistoryService.getHistoryForLead(leadId);
        return ResponseEntity.ok(history);
    }

    //  get one history row by its id
    @GetMapping("/{historyId}")
    public ResponseEntity<LeadHistoryResponse> getHistoryById(@PathVariable Long leadId,
                                                              @PathVariable Long historyId) {
        // (simple version: we ignore leadId check here)
        LeadHistoryResponse response = leadHistoryService.getHistoryById(historyId);
        return ResponseEntity.ok(response);
    }
}
