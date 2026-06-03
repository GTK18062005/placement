package com.placement.portal.service;

import com.placement.portal.dto.request.CompleteSignupRequest;
import com.placement.portal.model.User;
import com.placement.portal.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {
    
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    
    /**
     * Check if email already exists in the database
     */
    public boolean isEmailExists(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        return userRepository.findByEmail(email.toLowerCase().trim()).isPresent();
    }
    
    /**
     * Get user by email address
     */
    public Optional<User> getUserByEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return Optional.empty();
        }
        return userRepository.findByEmail(email.toLowerCase().trim());
    }
    
    /**
     * Get user by ID
     */
    public Optional<User> getUserById(Long userId) {
        if (userId == null || userId <= 0) {
            return Optional.empty();
        }
        return userRepository.findById(userId);
    }
    
    /**
     * Register a new user
     */
    @Transactional
    public User registerUser(CompleteSignupRequest request) {
        // Validate input
        validateUserInput(request);
        
        // Check if email already exists
        if (isEmailExists(request.getEmail())) {
            throw new RuntimeException("Email already exists. Please use a different email or login to your existing account.");
        }
        
        // Create new user
        User user = new User();
        user.setEmail(request.getEmail().toLowerCase().trim());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setName(request.getName().trim());
        user.setRole(request.getRole());
        user.setIsActive(true);
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());
        
        // Set verification status based on role
        if (User.ROLE_ADMIN.equals(request.getRole())) {
            user.setVerificationStatus(User.VERIFICATION_APPROVED);
        } else {
            user.setVerificationStatus(User.VERIFICATION_PENDING);
        }
        
        return userRepository.save(user);
    }
    
    /**
     * Verify user email after OTP verification
     */
    @Transactional
    public User verifyUserEmail(String email) {
        User user = getUserByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found with email: " + email));
        
        user.setVerificationStatus(User.VERIFICATION_APPROVED);
        user.setUpdatedAt(LocalDateTime.now());
        
        return userRepository.save(user);
    }
    
    /**
     * Authenticate user with email and password
     */
    public Optional<User> authenticateUser(String email, String rawPassword) {
        Optional<User> userOpt = getUserByEmail(email);
        
        if (userOpt.isEmpty()) {
            return Optional.empty();
        }
        
        User user = userOpt.get();
        
        // Check if password matches
        if (passwordEncoder.matches(rawPassword, user.getPassword())) {
            return Optional.of(user);
        }
        
        return Optional.empty();
    }
    
    /**
     * Update user password
     */
    @Transactional
    public User updatePassword(String email, String newPassword) {
        // Validate password
        if (newPassword == null || newPassword.trim().isEmpty()) {
            throw new IllegalArgumentException("Password cannot be empty");
        }
        
        if (newPassword.length() < 8) {
            throw new IllegalArgumentException("Password must be at least 8 characters long");
        }
        
        User user = getUserByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found with email: " + email));
        
        user.setPassword(passwordEncoder.encode(newPassword));
        user.setUpdatedAt(LocalDateTime.now());
        
        return userRepository.save(user);
    }
    
    /**
     * Update user profile information
     */
    @Transactional
    public User updateUserProfile(String email, String name) {
        User user = getUserByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found with email: " + email));
        
        if (name != null && !name.trim().isEmpty()) {
            user.setName(name.trim());
        }
        
        user.setUpdatedAt(LocalDateTime.now());
        
        return userRepository.save(user);
    }
    
    /**
     * Activate user account
     */
    @Transactional
    public User activateUser(String email) {
        User user = getUserByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found with email: " + email));
        
        if (!user.getIsActive()) {
            user.setIsActive(true);
            user.setUpdatedAt(LocalDateTime.now());
            return userRepository.save(user);
        }
        
        return user;
    }
    
    /**
     * Deactivate user account
     */
    @Transactional
    public User deactivateUser(String email) {
        User user = getUserByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found with email: " + email));
        
        if (user.getIsActive()) {
            user.setIsActive(false);
            user.setUpdatedAt(LocalDateTime.now());
            return userRepository.save(user);
        }
        
        return user;
    }
    
    /**
     * Get all users with a specific role
     */
    public List<User> getUsersByRole(String role) {
        if (role == null || role.trim().isEmpty()) {
            throw new IllegalArgumentException("Role cannot be empty");
        }
        
        return userRepository.findByRole(role);
    }
    
    /**
     * Get all active users
     */
    public List<User> getAllActiveUsers() {
        return userRepository.findByIsActiveTrue();
    }
    
    /**
     * Get all inactive users
     */
    public List<User> getAllInactiveUsers() {
        return userRepository.findByIsActiveFalse();
    }
    
    /**
     * Get all users with a specific verification status
     */
    public List<User> getUsersByVerificationStatus(String status) {
        if (status == null || status.trim().isEmpty()) {
            throw new IllegalArgumentException("Verification status cannot be empty");
        }
        
        return userRepository.findByVerificationStatus(status);
    }
    
    /**
     * Update user verification status
     */
    @Transactional
    public User updateVerificationStatus(String email, String status) {
        User user = getUserByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found with email: " + email));
        
        // Validate status
        if (!User.VERIFICATION_APPROVED.equals(status) && 
            !User.VERIFICATION_PENDING.equals(status) && 
            !User.VERIFICATION_REJECTED.equals(status)) {
            throw new IllegalArgumentException("Invalid verification status: " + status);
        }
        
        user.setVerificationStatus(status);
        user.setUpdatedAt(LocalDateTime.now());
        
        return userRepository.save(user);
    }
    
    /**
     * Check if user is verified
     */
    public boolean isUserVerified(String email) {
        Optional<User> userOpt = getUserByEmail(email);
        
        if (userOpt.isEmpty()) {
            return false;
        }
        
        User user = userOpt.get();
        return User.VERIFICATION_APPROVED.equals(user.getVerificationStatus());
    }
    
    /**
     * Check if user account is active
     */
    public boolean isUserActive(String email) {
        Optional<User> userOpt = getUserByEmail(email);
        
        if (userOpt.isEmpty()) {
            return false;
        }
        
        User user = userOpt.get();
        return user.getIsActive() != null && user.getIsActive();
    }
    
    /**
     * Delete user account (soft delete - deactivate)
     */
    @Transactional
    public void deleteUserAccount(String email) {
        User user = getUserByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found with email: " + email));
        
        user.setIsActive(false);
        user.setUpdatedAt(LocalDateTime.now());
        userRepository.save(user);
    }
    
    /**
     * Get total count of users
     */
    public long getTotalUserCount() {
        return userRepository.count();
    }
    
    /**
     * Get count of users by role
     */
    public long getUserCountByRole(String role) {
        if (role == null || role.trim().isEmpty()) {
            throw new IllegalArgumentException("Role cannot be empty");
        }
        
        return getUsersByRole(role).size();
    }
    
    /**
     * Get count of active users
     */
    public long getActiveUserCount() {
        return getAllActiveUsers().size();
    }
    
    /**
     * Get count of verified users
     */
    public long getVerifiedUserCount() {
        return getUsersByVerificationStatus(User.VERIFICATION_APPROVED).size();
    }
    
    /**
     * Get count of pending verification users
     */
    public long getPendingVerificationCount() {
        return getUsersByVerificationStatus(User.VERIFICATION_PENDING).size();
    }
    
    /**
     * Validate user email format
     */
    public boolean isValidEmailFormat(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        return email.matches(emailRegex);
    }
    
    /**
     * Validate password strength
     */
    public boolean isPasswordStrong(String password) {
        if (password == null || password.length() < 8) {
            return false;
        }
        
        // Check for uppercase
        if (!password.matches(".*[A-Z].*")) {
            return false;
        }
        
        // Check for lowercase
        if (!password.matches(".*[a-z].*")) {
            return false;
        }
        
        // Check for digits
        if (!password.matches(".*[0-9].*")) {
            return false;
        }
        
        return true;
    }
    
    /**
     * Validate user input
     */
    private void validateUserInput(CompleteSignupRequest request) {
        // Validate email
        if (request.getEmail() == null || request.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("Email is required");
        }
        
        if (!isValidEmailFormat(request.getEmail())) {
            throw new IllegalArgumentException("Email format is invalid");
        }
        
        // Validate name
        if (request.getName() == null || request.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Name is required");
        }
        
        if (request.getName().trim().length() < 2) {
            throw new IllegalArgumentException("Name must be at least 2 characters long");
        }
        
        // Validate password
        if (request.getPassword() == null || request.getPassword().isEmpty()) {
            throw new IllegalArgumentException("Password is required");
        }
        
        if (request.getPassword().length() < 8) {
            throw new IllegalArgumentException("Password must be at least 8 characters long");
        }
        
        // Validate role
        if (request.getRole() == null || request.getRole().trim().isEmpty()) {
            throw new IllegalArgumentException("Role is required");
        }
        
        String role = request.getRole();
        if (!User.ROLE_STUDENT.equals(role) && 
            !User.ROLE_ALUMNI.equals(role) && 
            !User.ROLE_ADMIN.equals(role)) {
            throw new IllegalArgumentException("Invalid role: " + role);
        }
        
        // Validate role-specific fields
        if (User.ROLE_STUDENT.equals(role)) {
            if (request.getRollNo() == null || request.getRollNo().trim().isEmpty()) {
                throw new IllegalArgumentException("Roll number is required for students");
            }
        }
        
        if (User.ROLE_ALUMNI.equals(role)) {
            if (request.getCompany() == null || request.getCompany().trim().isEmpty()) {
                throw new IllegalArgumentException("Company name is required for alumni");
            }
            if (request.getAlumniRole() == null || request.getAlumniRole().trim().isEmpty()) {
                throw new IllegalArgumentException("Job role is required for alumni");
            }
            if (request.getGraduationYear() == null || request.getGraduationYear() <= 0) {
                throw new IllegalArgumentException("Graduation year is required for alumni");
            }
        }
        
        if (User.ROLE_ADMIN.equals(role)) {
            if (request.getDepartment() == null || request.getDepartment().trim().isEmpty()) {
                throw new IllegalArgumentException("Department is required for administrators");
            }
        }
    }
    
    /**
     * Check if two passwords match
     */
    public boolean doPasswordsMatch(String rawPassword, String encodedPassword) {
        if (rawPassword == null || encodedPassword == null) {
            return false;
        }
        
        return passwordEncoder.matches(rawPassword, encodedPassword);
    }
    
    /**
     * Get user by ID and verify it's active
     */
    public Optional<User> getActiveUserById(Long userId) {
        Optional<User> userOpt = getUserById(userId);
        
        if (userOpt.isEmpty()) {
            return Optional.empty();
        }
        
        User user = userOpt.get();
        if (!user.getIsActive()) {
            return Optional.empty();
        }
        
        return Optional.of(user);
    }
    
    /**
     * Get user by email and verify it's active
     */
    public Optional<User> getActiveUserByEmail(String email) {
        Optional<User> userOpt = getUserByEmail(email);
        
        if (userOpt.isEmpty()) {
            return Optional.empty();
        }
        
        User user = userOpt.get();
        if (!user.getIsActive()) {
            return Optional.empty();
        }
        
        return Optional.of(user);
    }
    
    /**
     * Get user profile information
     */
    public User getUserProfile(String email) {
        return getUserByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found with email: " + email));
    }
    
    /**
     * Update user last login time (if tracking is needed)
     */
    @Transactional
    public User updateLastLogin(String email) {
        User user = getUserByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found with email: " + email));
        
        user.setUpdatedAt(LocalDateTime.now());
        
        return userRepository.save(user);
    }
}
