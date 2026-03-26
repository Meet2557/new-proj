package com.airfranceklm.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity @Table(name="users")
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class User {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(unique = true, nullable = false)
    private String email;
    @Column(name = "password_hash", nullable = false)
    private String passwordHash;
    @Column(name = "first_name", nullable = false)
    private String firstName;
    @Column(name = "last_name", nullable = false)
    private String lastName;
    private String phone;
    private String nationality;
    @Column(name = "date_of_birth")
    private LocalDate dateOfBirth;
    @Column(name = "passport_number")
    private String passportNumber;
    @Column(name = "passport_expiry")
    private LocalDate passportExpiry;
    @Enumerated(EnumType.STRING)
    private Enums.UserRole role;
    @Column(name="is_active")
    private boolean isActive = true;
    @CreationTimestamp @Column(name="created_at")
    private LocalDateTime createdAt;
    @UpdateTimestamp @Column(name="updated_at")
    private LocalDateTime updatedAt;
    @OneToOne(mappedBy = "user")
    private LoyaltyAccount loyaltyAccount;
    @OneToMany(mappedBy = "user")
    private List<Booking> bookings;
}
