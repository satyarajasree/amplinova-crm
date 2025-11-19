package com.amplinova.crm.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.*;

@Entity
@Table(name = "leads")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Lead {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerName;

    private String mobile;

    @Column(unique = true)
    private String email;

    private String location;

    private String status;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "source_id")
    private Source source;

    @Column
    private String businessCategory;

    @Column
    private String service;

    @Column
    private String priority;

    @Column(columnDefinition = "TEXT")
    private String note;

    private LocalDateTime followUpDate;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    // Assigned Sales or Manager user
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "assigned_to")
    private User assignedTo;


}
