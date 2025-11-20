package com.thewinnersolutions.mebroker.user_service.domain.repository;

import com.thewinnersolutions.mebroker.user_service.domain.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // The method name MUST match the field name in your User entity: findBy +
    // FieldName
    Optional<User> findByUserName(String user_name);

    // Search by email
    Optional<User> findByEmail(String email);

    // Search by phone
    Optional<User> findByPhone(String phone);

    // Check for email
    boolean existsByEmail(String email);

    // Check for phone
    boolean existsByPhone(String phone);

    // Email search with role fetching
    @Query("SELECT u FROM User u LEFT JOIN FETCH u.role WHERE u.email = :email")
    Optional<User> findByEmailWithRoles(@Param("email") String email);

    // Search by phone with roles
    @Query("SELECT u FROM User u LEFT JOIN FETCH u.role WHERE u.phone = :phone")
    Optional<User> findByPhoneWithRoles(@Param("phone") String phone);

    // Search by user ID with all relations fetched
    @Query("SELECT u FROM User u " +
            "LEFT JOIN FETCH u.userRoles ur " +
            "LEFT JOIN FETCH ur.role " +
            "LEFT JOIN FETCH u.otps " +
            "WHERE u.userId = :userId")
    Optional<User> findByIdWithDetails(@Param("userId") Long userId);

    // Search by active users only
    List<User> findByIsActiveTrue();

    // Search users by role
    @Query("SELECT u FROM User u WHERE u.role.roleId = :roleId")
    List<User> findByRoleId(@Param("roleId") Integer roleId);

    // Search users by role with pagination
    @Query("SELECT u FROM User u WHERE u.role.roleId = :roleId")
    Page<User> findByRoleId(@Param("roleId") Integer roleId, Pageable pageable);

    // Search for users who have a broker
    List<User> findByHaveBrokerTrue();

    // Search users by country
    List<User> findByCountryId(Integer countryId);

    // Search users by name (case-insensitive)
    List<User> findByUserNameContainingIgnoreCase(String userName);

    // Search users by email (case-insensitive)
    Optional<User> findByEmailIgnoreCase(String email);

    // Number of active users
    long countByIsActiveTrue();

    // Count users by role
    long countByRoleRoleId(Integer roleId);

    // Search for users who had their last order before a specific date
    List<User> findByLastOrderAtBefore(java.time.LocalDateTime date);

    // Search for users who have no recent requests
    @Query("SELECT u FROM User u WHERE u.lastOrderAt IS NULL OR u.lastOrderAt < :cutoffDate")
    List<User> findUsersWithNoRecentOrders(@Param("cutoffDate") java.time.LocalDateTime cutoffDate);

    // Update user status
    @Query("UPDATE User u SET u.isActive = :isActive WHERE u.userId = :userId")
    @org.springframework.data.jpa.repository.Modifying
    @org.springframework.transaction.annotation.Transactional
    int updateUserStatus(@Param("userId") Long userId, @Param("isActive") Boolean isActive);
}