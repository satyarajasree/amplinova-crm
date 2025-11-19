package com.amplinova.crm.dto.leads;

import lombok.*;

import java.time.LocalDateTime;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LeadRequest {
    private String customerName;
    private String mobile;
    private String email;
    private String location;
    private Long sourceId;
    private String businessCategory;
    private String service;
    private String priority;
    private String note;
    private LocalDateTime followUpDate;
    private Long assignedToId; // sales/manager
}
