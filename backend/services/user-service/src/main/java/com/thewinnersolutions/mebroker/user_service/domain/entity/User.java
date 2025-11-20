package com.thewinnersolutions.mebroker.user_service.domain.entity;

import lombok.*;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = { "role", "createdByUser", "updatedByUser" })
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Integer userId;

    @Column(name = "country_id", nullable = false)
    private Integer countryId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "role_id", nullable = false)
    private SystemRole role;

    @Column(name = "user_name", length = 100)
    private String userName;

    @Column(name = "email", length = 100, unique = true)
    private String email;

    @Column(name = "password_hash", length = 255)
    private String passwordHash;

    @Column(name = "phone", length = 20, unique = true)
    private String phone;

    /**
     * License number is required only if the user's role is associated with the
     * Breakdown Service.
     * For all other roles, this field should be null or ignored.
     */
    @Column(name = "license_number", length = 50)
    private String licenseNumber;

    @Column(name = "attachment_file_id", nullable = false)
    private Integer attachmentFileId;

    @Column(name = "last_order_at")
    private LocalDateTime lastOrderAt;

    @Column(name = "is_active")
    private Boolean isActive = true;

    @Column(name = "have_broker", nullable = false)
    private Boolean haveBroker = false;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by", referencedColumnName = "user_id", nullable = false)
    private User createdByUser;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "updated_by", referencedColumnName = "user_id")
    private User updatedByUser;

    // Relationship to UserOTP
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<UserOTP> otps = new ArrayList<>();

    // Helper methods
    public boolean isAdmin() {
        return this.role != null && "Admin".equals(this.role.getRoleTitle());
    }

    public boolean isBroker() {
        return this.role != null && "Broker".equals(this.role.getRoleTitle());
    }

    public boolean isClient() {
        return this.role != null && "Client".equals(this.role.getRoleTitle());
    }

    public boolean isProvider() {
        return this.role != null && "Provider".equals(this.role.getRoleTitle());
    }

    public boolean isShopOwner() {
        return this.role != null && "Shop Owner".equals(this.role.getRoleTitle());
    }

}