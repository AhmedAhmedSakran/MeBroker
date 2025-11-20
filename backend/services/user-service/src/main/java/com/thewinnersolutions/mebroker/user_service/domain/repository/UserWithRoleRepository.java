package com.thewinnersolutions.mebroker.user_service.domain.repository;

import com.thewinnersolutions.mebroker.user_service.domain.entity.UserWithRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Repository
public interface UserWithRoleRepository extends JpaRepository<UserWithRole, Integer> {

    // Search by specific user roles
    List<UserWithRole> findByUserUserId(Long userId);

    // Search only for specific active user roles
    List<UserWithRole> findByUserUserIdAndIsActiveTrue(Long userId);

    // Search for users with a specific role
    List<UserWithRole> findByRoleRoleId(Integer roleId);

    // Search for active users with a specific role
    List<UserWithRole> findByRoleRoleIdAndIsActiveTrue(Integer roleId);

    // Search by role for a specific user
    Optional<UserWithRole> findByUserUserIdAndRoleRoleId(Long userId, Integer roleId);

    // Check if a user role exists
    boolean existsByUserUserIdAndRoleRoleIdAndIsActiveTrue(Long userId, Integer roleId);

    // Number of active roles used
    long countByUserUserIdAndIsActiveTrue(Long userId);

    // Disable all user roles
    @Modifying
    @Transactional
    @Query("UPDATE UserWithRole ur SET ur.isActive = false, ur.updatedAt = CURRENT_TIMESTAMP WHERE ur.user.userId = :userId")
    int deactivateAllUserRoles(@Param("userId") Long userId);

    // Disable a specific role for a user
    @Modifying
    @Transactional
    @Query("UPDATE UserWithRole ur SET ur.isActive = false, ur.updatedAt = CURRENT_TIMESTAMP WHERE ur.user.userId = :userId AND ur.role.roleId = :roleId")
    int deactivateUserRole(@Param("userId") Long userId, @Param("roleId") Integer roleId);

    // Activate a specific role for a user
    @Modifying
    @Transactional
    @Query("UPDATE UserWithRole ur SET ur.isActive = true, ur.updatedAt = CURRENT_TIMESTAMP WHERE ur.user.userId = :userId AND ur.role.roleId = :roleId")
    int activateUserRole(@Param("userId") Long userId, @Param("roleId") Integer roleId);

    // Search by expired roles (deleted)
    List<UserWithRole> findByIsDeletedTrue();

    // Search by user roles with all details
    @Query("SELECT ur FROM UserWithRole ur " +
            "LEFT JOIN FETCH ur.role " +
            "LEFT JOIN FETCH ur.user " +
            "WHERE ur.user.userId = :userId AND ur.isActive = true")
    List<UserWithRole> findUserRolesWithDetails(@Param("userId") Long userId);
}