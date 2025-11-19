package com.amplinova.crm.dto.leads;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LeadResponse {

    private Long id;
    private String customerName;
    private String mobile;
    private String email;
    private String location;
    private String sourceName;
    private String businessCategory;
    private String service;
    private String priority;
    private String note;
    private LocalDateTime followUpDate;
    private String assignedToName;
}
