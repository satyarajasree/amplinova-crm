package com.amplinova.crm.dto.leadhistory;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class LeadHistoryResponse {

    private Long id;

    // Which lead this history belongs to
    private Long leadId;

    private LocalDateTime contactDate;
    private LocalDateTime nextScheduleDateTime;

    private String description;
    private String status;
    private String priority;
    private String calledNumber;
    private String callType;
    private String callDuration;
    private String recordedFileName;

    private Long processedByUserId;
    private String processedByName;   // from User.fullName

    private String location;
    private String selfieUrl;
}
