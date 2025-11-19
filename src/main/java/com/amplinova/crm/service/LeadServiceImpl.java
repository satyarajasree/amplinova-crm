package com.amplinova.crm.service;
import com.amplinova.crm.dto.leads.LeadRequest;
import com.amplinova.crm.dto.leads.LeadResponse;
import com.amplinova.crm.entity.Lead;
import com.amplinova.crm.entity.Source;
import com.amplinova.crm.entity.User;
import com.amplinova.crm.repository.LeadRepository;
import com.amplinova.crm.repository.SourceRepository;
import com.amplinova.crm.repository.UserRepository;
import com.amplinova.crm.service.LeadService;
import com.amplinova.crm.util.LoggedInUserUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LeadServiceImpl implements LeadService {

    private final LeadRepository leadRepository;
    private final UserRepository userRepository;
    private final SourceRepository sourceRepository;
    private final LoggedInUserUtil loggedInUserUtil;

    @Override
    public void createLead(LeadRequest request) {
        User loggedUser = loggedInUserUtil.get(); // Currently logged-in user

        Lead lead = Lead.builder()
                .customerName(request.getCustomerName())
                .mobile(request.getMobile())
                .email(request.getEmail())
                .location(request.getLocation())
                .source(request.getSourceId() != null ?
                        sourceRepository.findById(request.getSourceId()).orElse(null) : null)
                .businessCategory(request.getBusinessCategory())
                .service(request.getService())
                .priority(request.getPriority())
                .note(request.getNote())
                .followUpDate(request.getFollowUpDate())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .assignedTo(request.getAssignedToId() != null ?
                        userRepository.findById(request.getAssignedToId()).orElse(null) : null)
                .build();

        leadRepository.save(lead);
    }

    @Override
    public List<LeadResponse> getAllLeads() {
        User loggedUser = loggedInUserUtil.get();

        // Admin sees all, others only assigned leads
        List<Lead> leads;
        if (loggedUser.getRole().getName().name().equals("ADMIN")) {
            leads = leadRepository.findAll();
        } else {
            leads = leadRepository.findByAssignedTo(loggedUser);
        }

        return leads.stream().map(this::mapToResponse).toList();
    }

    @Override
    public LeadResponse getLead(Long id) {
        Lead lead = leadRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lead not found"));
        return mapToResponse(lead);
    }

    @Override
    public void updateLead(Long id, LeadRequest request) {
        Lead lead = leadRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lead not found"));

        lead.setCustomerName(request.getCustomerName());
        lead.setMobile(request.getMobile());
        lead.setEmail(request.getEmail());
        lead.setLocation(request.getLocation());
        lead.setSource(request.getSourceId() != null ?
                sourceRepository.findById(request.getSourceId()).orElse(null) : null);
        lead.setBusinessCategory(request.getBusinessCategory());
        lead.setService(request.getService());
        lead.setPriority(request.getPriority());
        lead.setNote(request.getNote());
        lead.setFollowUpDate(request.getFollowUpDate());
        lead.setUpdatedAt(LocalDateTime.now());
        lead.setAssignedTo(request.getAssignedToId() != null ?
                userRepository.findById(request.getAssignedToId()).orElse(null) : null);

        leadRepository.save(lead);
    }

    @Override
    public void deleteLead(Long id) {
        Lead lead = leadRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lead not found"));
        leadRepository.delete(lead);
    }

    private LeadResponse mapToResponse(Lead lead) {
        return LeadResponse.builder()
                .id(lead.getId())
                .customerName(lead.getCustomerName())
                .mobile(lead.getMobile())
                .email(lead.getEmail())
                .location(lead.getLocation())
                .sourceName(lead.getSource() != null ? lead.getSource().getName() : null)
                .businessCategory(lead.getBusinessCategory())
                .service(lead.getService())
                .priority(lead.getPriority())
                .note(lead.getNote())
                .followUpDate(lead.getFollowUpDate())
                .assignedToName(lead.getAssignedTo() != null ? lead.getAssignedTo().getFullName() : null)
                .build();
    }
}
