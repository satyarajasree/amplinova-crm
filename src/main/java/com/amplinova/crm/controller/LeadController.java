package com.amplinova.crm.controller;

import com.amplinova.crm.dto.ApiResponse;
import com.amplinova.crm.dto.leads.LeadRequest;
import com.amplinova.crm.service.LeadService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/leads")
@RequiredArgsConstructor
public class LeadController {

    private final LeadService leadService;

    // Create lead → requires CREATE_LEAD authority
    @PostMapping
    @PreAuthorize("hasRole('ADMIN') or hasAuthority('CREATE_LEAD')")
    public ResponseEntity<ApiResponse> createLead(@RequestBody LeadRequest request) {
        leadService.createLead(request);
        return ResponseEntity.ok(ApiResponse.success("Lead created successfully", null));
    }

    // Get all leads → requires VIEW_LEAD authority
    @GetMapping
    @PreAuthorize("hasRole('ADMIN') or hasAuthority('VIEW_LEAD') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse> getAllLeads() {
        return ResponseEntity.ok(ApiResponse.success("Leads fetched successfully",
                leadService.getAllLeads()));
    }

    // Get a single lead → requires VIEW_LEAD authority
    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or hasAuthority('VIEW_LEAD')")
    public ResponseEntity<ApiResponse> getLead(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success("Lead fetched successfully",
                leadService.getLead(id)));
    }

    // Update lead → requires UPDATE_LEAD authority
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or hasAuthority('UPDATE_LEAD')")
    public ResponseEntity<ApiResponse> updateLead(@PathVariable Long id,
                                                  @RequestBody LeadRequest request) {
        leadService.updateLead(id, request);
        return ResponseEntity.ok(ApiResponse.success("Lead updated successfully", null));
    }

    // Delete lead → requires DELETE_LEAD authority
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or hasAuthority('DELETE_LEAD')")
    public ResponseEntity<ApiResponse> deleteLead(@PathVariable Long id) {
        leadService.deleteLead(id);
        return ResponseEntity.ok(ApiResponse.success("Lead deleted successfully", null));
    }
}
