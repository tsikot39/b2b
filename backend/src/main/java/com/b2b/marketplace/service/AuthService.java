package com.b2b.marketplace.service;

import com.b2b.marketplace.dto.*;
import com.b2b.marketplace.entity.User;
import com.b2b.marketplace.entity.Role;
import com.b2b.marketplace.entity.Company;
import com.b2b.marketplace.repository.UserRepository;
import com.b2b.marketplace.repository.RoleRepository;
import com.b2b.marketplace.repository.CompanyRepository;
import com.b2b.marketplace.security.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Service for authentication operations
 */
@Service
@RequiredArgsConstructor
@Transactional
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final CompanyRepository companyRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    /**
     * Authenticate user and generate JWT token
     */
    public AuthResponse authenticate(AuthRequest request) {
        // Authenticate user
        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );

        // Get user details
        User user = userRepository.findByEmailIgnoreCase(request.getEmail())
            .orElseThrow(() -> new RuntimeException("User not found"));

        // Update last login time
        user.setLastLoginAt(LocalDateTime.now());
        userRepository.save(user);

        // Generate JWT token
        String token = jwtTokenProvider.generateTokenFromEmail(user.getEmail());

        // Convert to DTO
        UserDto userDto = convertToUserDto(user);

        return new AuthResponse(token, userDto);
    }

    /**
     * Register new user
     */
    public AuthResponse register(RegisterRequest request) {
        // Check if user already exists
        if (userRepository.findByEmailIgnoreCase(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already registered");
        }

        // Create new user
        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setPhone(request.getPhoneNumber());
        user.setStatus(User.UserStatus.ACTIVE);
        user.setCreatedAt(LocalDateTime.now());
        user.setLastLoginAt(LocalDateTime.now());

        // Set default role
        Role defaultRole = roleRepository.findByName("BUYER")
            .orElseThrow(() -> new RuntimeException("Default role not found"));
        Set<Role> roles = new HashSet<>();
        roles.add(defaultRole);
        user.setRoles(roles);

        // Create company if provided
        if (request.getCompanyName() != null && !request.getCompanyName().trim().isEmpty()) {
            Company company = new Company();
            company.setName(request.getCompanyName());
            company.setStatus(Company.CompanyStatus.ACTIVE);
            company.setCreatedAt(LocalDateTime.now());
            company = companyRepository.save(company);
            user.setCompany(company);
        }

        // Save user
        user = userRepository.save(user);

        // Generate JWT token
        String token = jwtTokenProvider.generateTokenFromEmail(user.getEmail());

        // Convert to DTO
        UserDto userDto = convertToUserDto(user);

        return new AuthResponse(token, userDto);
    }

    /**
     * Get current user from JWT token
     */
    public UserDto getCurrentUser(String token) {
        String email = jwtTokenProvider.getEmailFromToken(token.replace("Bearer ", ""));
        User user = userRepository.findByEmailIgnoreCase(email)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        return convertToUserDto(user);
    }

    /**
     * Refresh JWT token
     */
    public AuthResponse refreshToken(String token) {
        String email = jwtTokenProvider.getEmailFromToken(token.replace("Bearer ", ""));
        User user = userRepository.findByEmailIgnoreCase(email)
            .orElseThrow(() -> new RuntimeException("User not found"));

        String newToken = jwtTokenProvider.generateTokenFromEmail(user.getEmail());

        UserDto userDto = convertToUserDto(user);
        return new AuthResponse(newToken, userDto);
    }

    /**
     * Logout user (token invalidation would be handled by frontend)
     */
    public void logout(String token) {
        // In a real application, you might want to blacklist the token
        // For now, we'll just log the logout attempt
        System.out.println("User logged out with token: " + token);
    }

    /**
     * Convert User entity to UserDto
     */
    private UserDto convertToUserDto(User user) {
        UserDto userDto = new UserDto();
        userDto.setId(user.getId());
        userDto.setEmail(user.getEmail());
        userDto.setFirstName(user.getFirstName());
        userDto.setLastName(user.getLastName());
        userDto.setPhoneNumber(user.getPhone());
        userDto.setStatus(user.getStatus().toString());
        // userDto.setProfileImageUrl(user.getProfileImageUrl()); // Field doesn't exist in User entity
        userDto.setCreatedAt(user.getCreatedAt());
        userDto.setLastLoginAt(user.getLastLoginAt());

        // Set roles
        List<String> roleNames = user.getRoles().stream()
            .map(Role::getName)
            .collect(Collectors.toList());
        userDto.setRoles(roleNames);

        // Set permissions (you would implement this based on your role-permission mapping)
        List<String> permissions = user.getRoles().stream()
            .flatMap(role -> role.getPermissions().stream())
            .map(permission -> permission.getName())
            .distinct()
            .collect(Collectors.toList());
        userDto.setPermissions(permissions);

        // Set company
        if (user.getCompany() != null) {
            CompanyDto companyDto = new CompanyDto();
            companyDto.setId(user.getCompany().getId());
            companyDto.setName(user.getCompany().getName());
            companyDto.setDescription(user.getCompany().getDescription());
            companyDto.setIndustry(user.getCompany().getIndustry());
            companyDto.setWebsite(user.getCompany().getWebsite());
            companyDto.setLogoUrl(user.getCompany().getLogoUrl());
            companyDto.setStatus(user.getCompany().getStatus().toString());
            companyDto.setCreatedAt(user.getCompany().getCreatedAt());
            userDto.setCompany(companyDto);
        }

        return userDto;
    }
}
