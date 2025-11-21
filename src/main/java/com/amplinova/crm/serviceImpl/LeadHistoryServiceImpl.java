package com.amplinova.crm.serviceImpl;

import com.amplinova.crm.dto.leadhistory.LeadHistoryRequest;
import com.amplinova.crm.dto.leadhistory.LeadHistoryResponse;
import com.amplinova.crm.entity.Lead;
import com.amplinova.crm.entity.LeadHistory;
import com.amplinova.crm.entity.User;
import com.amplinova.crm.repository.LeadHistoryRepository;
import com.amplinova.crm.repository.LeadRepository;
import com.amplinova.crm.repository.UserRepository;
import com.amplinova.crm.service.LeadHistoryService;
import com.amplinova.crm.util.LoggedInUserUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LeadHistoryServiceImpl implements LeadHistoryService {

    private final LeadHistoryRepository leadHistoryRepository;
    private final LeadRepository leadRepository;
    private final UserRepository userRepository;
    private final LoggedInUserUtil loggedInUserUtil;

    @Override
    public void addHistory(Long leadId, LeadHistoryRequest request) {

        // 1. Find the lead
        Lead lead = leadRepository.findById(leadId)
                .orElseThrow(() -> new RuntimeException("Lead not found"));

        // 2. Find processedBy user (if given)
        User processedBy = loggedInUserUtil.get();
        if (request.getProcessedByUserId() != null) {
            processedBy = userRepository.findById(request.getProcessedByUserId())
                    .orElseThrow(() -> new RuntimeException("User not found"));
        }

        // 3. Create LeadHistory entity
        LeadHistory history = LeadHistory.builder()
                .lead(lead)
                .contactDate(LocalDateTime.now())
                .nextScheduleDateTime(request.getNextScheduleDateTime())
                .description(request.getDescription())
                .status(request.getStatus())
                .priority(request.getPriority())
                .calledNumber(request.getCalledNumber())
                .callType(request.getCallType())
                .callDuration(request.getCallDuration())
                .recordedFileName(request.getRecordedFileName())
                .processedBy(processedBy)
                .location(request.getLocation())
                .selfieUrl(request.getSelfieUrl())
                .build();

        // 4. Save
        leadHistoryRepository.save(history);
    }

    @Override
    public List<LeadHistoryResponse> getHistoryForLead(Long leadId) {

        Lead lead = leadRepository.findById(leadId)
                .orElseThrow(() -> new RuntimeException("Lead not found"));

        List<LeadHistory> historyList =
                leadHistoryRepository.findByLeadOrderByContactDateDesc(lead);

        return historyList.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    //  get one history row by its id
    @Override
    public LeadHistoryResponse getHistoryById(Long historyId) {
        LeadHistory history = leadHistoryRepository.findById(historyId)
                .orElseThrow(() -> new RuntimeException("Lead history not found"));
        return toResponse(history);
    }

    // -------- helper mapping method --------

    private LeadHistoryResponse toResponse(LeadHistory history) {
        LeadHistoryResponse dto = new LeadHistoryResponse();
        dto.setId(history.getId());
        dto.setLeadId(history.getLead().getId());
        dto.setContactDate(history.getContactDate());
        dto.setNextScheduleDateTime(history.getNextScheduleDateTime());
        dto.setDescription(history.getDescription());
        dto.setStatus(history.getStatus());
        dto.setPriority(history.getPriority());
        dto.setCalledNumber(history.getCalledNumber());
        dto.setCallType(history.getCallType());
        dto.setCallDuration(history.getCallDuration());
        dto.setRecordedFileName(history.getRecordedFileName());

        if (history.getProcessedBy() != null) {
            dto.setProcessedByUserId(history.getProcessedBy().getId());
            dto.setProcessedByName(history.getProcessedBy().getFullName());
        }

        dto.setLocation(history.getLocation());
        dto.setSelfieUrl(history.getSelfieUrl());
        return dto;
    }
}
