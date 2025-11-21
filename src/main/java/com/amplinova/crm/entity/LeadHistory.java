package com.amplinova.crm.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "lead_history")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LeadHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 👉 which lead this history row belongs to
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lead_id", nullable = false)
    private Lead lead;

    // CONTACT DATE
    private LocalDateTime contactDate;

    // NEXT SCHEDULE DATE & TIME
    private LocalDateTime nextScheduleDateTime;

    // DESCRIPTION
    @Column(columnDefinition = "TEXT")
    private String description;

    // STATUS (e.g., Interested, Not Interested...)
    private String status;

    // PRIORITY (Low / Medium / High)
    private String priority;

    // CALLED NUMBER
    private String calledNumber;

    // CALL TYPE (Incoming / Outgoing / Missed)
    private String callType;

    // CALL DURATION (keep it simple as text like "05:13")
    private String callDuration;

    // RECORDED FILE NAME
    private String recordedFileName;

    // PROCESSED BY (user who made the call / updated)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "processed_by")
    private User processedBy;

    // LOCATION
    private String location;

    // SELFIE (store image URL or file path)
    private String selfieUrl;
}
