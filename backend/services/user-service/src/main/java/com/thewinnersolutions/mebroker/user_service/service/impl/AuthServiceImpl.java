package com.thewinnersolutions.mebroker.user_service.service.impl;

import org.springframework.security.core.token.TokenService;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.thewinnersolutions.mebroker.user_service.api.dto.request.UserCreateRequest;
import com.thewinnersolutions.mebroker.user_service.domain.entity.SystemRole;
import com.thewinnersolutions.mebroker.user_service.domain.entity.User;
import com.thewinnersolutions.mebroker.user_service.domain.repository.SystemRoleRepository;
import com.thewinnersolutions.mebroker.user_service.domain.repository.UserRepository;
import com.thewinnersolutions.mebroker.user_service.exception.UserAlreadyExistsException;
import com.thewinnersolutions.mebroker.user_service.service.interfaces.AuthService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final SystemRoleRepository systemRoleRepository;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokenService;
    private final String Provider_RoleTitle = "Driver"; // only in breakdown service

    @Override
    public void registerNewUser(UserCreateRequest request) {

        if (userRepository.findByUserName(request.getUserName()).isPresent()) {
            throw new UserAlreadyExistsException("Username already taken.");
        }

        String encodedPassword = passwordEncoder.encode(request.getRawPassword());

        SystemRole role = systemRoleRepository.findByRoleTitle(request.getRoleTitle())
                .orElseThrow(() -> new EntityNotFoundException("Role not found with Title: " + request.getRoleTitle()));

        if (request.getRoleTitle() == Provider_DRIVER_ROLE_ID &&
                (request.getLicenseNumber() == null || request.getLicenseNumber().isBlank())) {
            throw new IllegalArgumentException("License number is required for drivers.");
        }

        // You must also fetch the User entity for 'createdByUser' (Assuming you have
        // a way to get the current logged-in user)
        User creator = getLoggedInUser(); // Placeholder for fetching current user

        User newUser = User.builder()
                .countryId(request.getCountryId())
                .role(role) // Must pass the SystemRole entity, not just the ID
                .userName(request.getUserName())
                .email(request.getEmail())
                .passwordHash(encodedPassword) // Use the hashed password
                .phone(request.getPhone())
                .licenseNumber(request.getLicenseNumber())
                .attachmentFileId(request.getAttachmentFileId())
                // Default values set in the entity are usually handled by the Builder,
                // but you can set them explicitly if needed
                .isActive(true)
                .haveBroker(false)
                .createdByUser(creator) // Set the creator
                // Leave userId, createdAt, updatedAt to be handled by JPA/DB
                .build();

        userRepository.save(newUser);
    }

}
