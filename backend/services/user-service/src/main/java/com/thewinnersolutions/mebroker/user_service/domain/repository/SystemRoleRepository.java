package com.thewinnersolutions.mebroker.user_service.domain.repository;

import com.thewinnersolutions.mebroker.user_service.domain.entity.SystemRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface SystemRoleRepository extends JpaRepository<SystemRole, Integer> {

    // Search by role Title
    @Query(value = "SELECT * FROM system_roles WHERE LOWER(role_title) = LOWER(:roleTitle) AND is_active = true LIMIT 1", nativeQuery = true)
    Optional<SystemRole> findByRoleTitle(@Param("roleTitle") String roleTitle);

    // Search by role Title (case-insensitive)
    Optional<SystemRole> findByRoleTitleIgnoreCase(String roleTitle);

    // Search by Active roles only
    List<SystemRole> findByIsActiveTrue();

    // Active roles are sorted by order
    List<SystemRole> findByIsActiveTrueOrderBySortOrderAsc();

    // Check if a role exists by Title
    boolean existsByRoleTitle(String roleTitle);

    // Search for roles that contain a word in the description
    List<SystemRole> findByRoleDescriptionContainingIgnoreCase(String keyword);

    // Search roles by order
    List<SystemRole> findBySortOrderGreaterThanEqual(Integer minSortOrder);

    // Number of users in each role
    @Query("SELECT r.roleId, r.roleTitle, COUNT(u) FROM SystemRole r LEFT JOIN User u ON u.role.roleId = r.roleId GROUP BY r.roleId, r.roleTitle")
    List<Object[]> countUsersPerRole();

    // Search by role with users
    @Query("SELECT r FROM SystemRole r LEFT JOIN FETCH r.users WHERE r.roleId = :roleId")
    Optional<SystemRole> findByIdWithUsers(@Param("roleId") Integer roleId);

}