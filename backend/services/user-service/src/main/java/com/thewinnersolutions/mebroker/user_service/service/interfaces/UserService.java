package com.thewinnersolutions.mebroker.user_service.service.interfaces;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.thewinnersolutions.mebroker.user_service.api.dto.request.ChangePasswordRequest;
import com.thewinnersolutions.mebroker.user_service.api.dto.request.UserCreateRequest;
import com.thewinnersolutions.mebroker.user_service.api.dto.request.UserUpdateRequest;
import com.thewinnersolutions.mebroker.user_service.api.dto.response.UserResponse;

public interface UserService {

    // Create a new user
    UserResponse createUser(UserCreateRequest request);

    // Fetch a specific user
    UserResponse getUserById(Long userId);

    // Update user data
    UserResponse updateUser(Long userId, UserUpdateRequest request);

    // Delete user (physical or logical)
    void deleteUser(Long userId);

    // Fetch all users (with Pagination)
    Page<UserResponse> getAllUsers(Pageable pageable);

    // Fetch users by role
    List<UserResponse> getUsersByRole(Integer roleId);

    // Check user Existence by email
    boolean existsByEmail(String email);

    // Activate or deactivate a user
    void setUserActiveStatus(Long userId, boolean isActive);

    // Change password (from within the system after verification)
    void changePassword(Long userId, ChangePasswordRequest request);

    // Fetch only activated users
    Page<UserResponse> getActiveUsers(Pageable pageable);
}