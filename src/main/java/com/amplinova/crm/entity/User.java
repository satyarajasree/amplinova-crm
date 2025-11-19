package com.amplinova.crm.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.*;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String fullName;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(unique = true)
    private String username;

    private String password;

    @Column(name = "profile_image")
    private String profileImage;

    private String gender;

    @Column(unique = true)
    private String AssignedMobileNumber;

    @Column(columnDefinition = "TEXT")
    private String address;

    // Assigning user to a role
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "role_id", nullable = false)
    private Role role;

    // Hierarchy
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assigned_under")
    private User assignedUnder;

    @OneToMany(mappedBy = "assignedUnder", cascade = CascadeType.ALL)
    private List<User> subordinates = new ArrayList<>();
}
