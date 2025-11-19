package com.amplinova.crm.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "sources")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Source {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Example: Google Ads, Facebook, Reference, Website, Walk-in etc.
    @Column(nullable = false, unique = true)
    private String name;

    // Created timestamp
    private LocalDateTime createdAt;

    // Who created this source
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by")
    private User createdBy;
}
