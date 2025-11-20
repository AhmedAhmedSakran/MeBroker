package com.thewinnersolutions.mebroker.user_service.service.interfaces;

import java.util.List;
import java.util.Optional;

import com.thewinnersolutions.mebroker.user_service.domain.entity.SystemRole;

public interface UserRoleService {

    // Create a new role
    void createRole(String roleName, String description);

    // Get all roles
    List<SystemRole> getAllRoles();

    // Get a single role by name
    Optional<SystemRole> getRoleByName(String roleName);

    // Update role data (description or status)
    void updateRole(Long roleId, String newDescription, boolean isActive);

    // Change the role status only (activate/disable)
    void setRoleActiveStatus(Long roleId, boolean isActive);

    // update Activation status for role
    void deleteRole(Long roleId);

    // Associate a role with a user
    void assignRoleToUser(Long userId, Long roleId);

    // Remove a role from a user
    void removeRoleFromUser(Long userId, Long roleId);

    // Get a specific user's roles
    List<SystemRole> getUserRoles(Long userId);

    // Check if the user has a specific role
    boolean userHasRole(Long userId, String roleName);
}