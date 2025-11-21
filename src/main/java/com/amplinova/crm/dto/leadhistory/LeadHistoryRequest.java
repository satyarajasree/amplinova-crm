package com.amplinova.crm.dto.leadhistory;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class LeadHistoryRequest {

    // CONTACT DATE
    private LocalDateTime contactDate;

    // NEXT SCHEDULE DATE & TIME
    private LocalDateTime nextScheduleDateTime;

    // DESCRIPTION
    private String description;

    // STATUS (e.g. Interested, Not Interested, Follow Up etc.)
    private String status;

    // PRIORITY (LOW / MEDIUM / HIGH)
    private String priority;

    // CALLED NUMBER
    private String calledNumber;

    // CALL TYPE (Incoming / Outgoing / Missed)
    private String callType;

    // CALL DURATION (you can store as text like "05:13" or "2 min")
    private String callDuration;

    // RECORDED FILE NAME
    private String recordedFileName;

    // PROCESSED BY (user id of the person who handled this)
    private Long processedByUserId;

    // LOCATION
    private String location;

    // SELFIE (URL or file path)
    private String selfieUrl;
}
