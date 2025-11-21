package com.amplinova.crm.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "lead_tasks")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LeadTask {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // which lead this task belongs to
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lead_id", nullable = false)
    private Lead lead;

    // Task Title
    private String title;

    // Task Start Date
    private LocalDateTime startDate;

    // Task End Date
    private LocalDateTime endDate;

    // Task Assign To
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assigned_to")
    private User assignedTo;

    // Task Observer
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "observer_id")
    private User observer;

    // Task Priority (LOWER / MEDIUM / HIGHER etc.)
    private String priority;

    // Description (long text)
    @Column(columnDefinition = "TEXT")
    private String description;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
