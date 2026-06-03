package com.placement.portal.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.placement.portal.dto.request.LoginRequest;
import com.placement.portal.dto.request.RegisterRequest;
import com.placement.portal.dto.response.AuthResponse;
import com.placement.portal.model.Admin;
import com.placement.portal.model.Alumni;
import com.placement.portal.model.Student;
import com.placement.portal.model.User;
import com.placement.portal.repository.AdminRepository;
import com.placement.portal.repository.AlumniRepository;
import com.placement.portal.repository.StudentRepository;
import com.placement.portal.repository.UserRepository;
import com.placement.portal.utils.JwtUtil;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final StudentRepository studentRepository;
    private final AlumniRepository alumniRepository;
    private final AdminRepository adminRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;

    public AuthResponse register(RegisterRequest request) {
        // Validate email format
        if (request.getEmail() == null || !isValidEmail(request.getEmail())) {
            throw new IllegalArgumentException("Invalid email format");
        }
        
        String role = request.getRole();
        
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        User user = createUser(request, role);
        user = userRepository.save(user);
        createRoleSpecificEntity(request, role, user);
        
        return createAuthResponse(user);
    }

    public AuthResponse login(LoginRequest request) {
        // Validate email format
        if (request.getEmail() == null || request.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("Email cannot be empty");
        }
        
        if (!isValidEmail(request.getEmail())) {
            throw new IllegalArgumentException("Invalid email format. Please provide a valid email address.");
        }
        
        if (request.getPassword() == null || request.getPassword().trim().isEmpty()) {
            throw new IllegalArgumentException("Password cannot be empty");
        }
        
        // Find user by email
        User user = userRepository.findByEmail(request.getEmail())
            .orElseThrow(() -> new RuntimeException("User not found with email: " + request.getEmail()));
        
        // Verify password
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }
        
        // Authenticate user
        try {
            authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
            );
        } catch (Exception e) {
            throw new RuntimeException("Authentication failed");
        }
        
        return createAuthResponse(user);
    }

    private boolean isValidEmail(String email) {
        // RFC 5322 simplified email validation
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        return email.matches(emailRegex);
    }

    private User createUser(RegisterRequest request, String role) {
        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(role);
        user.setName(request.getName());
        
        if (User.ROLE_ADMIN.equals(role)) {
            user.setVerificationStatus(User.VERIFICATION_APPROVED);
        } else {
            user.setVerificationStatus(User.VERIFICATION_PENDING);
        }
        
        user.setIsActive(true);
        return user;
    }

    private void createRoleSpecificEntity(RegisterRequest request, String role, User user) {
        switch (role) {
            case User.ROLE_STUDENT:
                createStudent(request, user);
                break;
            case User.ROLE_ALUMNI:
                createAlumni(request, user);
                break;
            case User.ROLE_ADMIN:
                createAdmin(request, user);
                break;
        }
    }

    private void createStudent(RegisterRequest request, User user) {
        Student student = new Student();
        student.setUser(user);
        student.setName(request.getName());
        student.setRollNumber(request.getRollNo());
        student.setAcademicVerified(false);
        student.setEmail(user.getEmail());
        student.setRole(user.getRole());
        student.setVerificationStatus(user.getVerificationStatus());
        student.setIsActive(true);
        studentRepository.save(student);
    }

    private void createAlumni(RegisterRequest request, User user) {
        Alumni alumni = new Alumni();
        alumni.setUser(user);
        alumni.setName(request.getName());
        alumni.setCompany(request.getCompany());
        alumni.setJobRole(request.getAlumniRole());
        alumni.setGraduationYear(request.getGraduationYear());
        alumni.setVerified(false);
        alumni.setEmail(user.getEmail());
        alumni.setRole(user.getRole());
        alumni.setVerificationStatus(user.getVerificationStatus());
        alumni.setIsActive(true);
        alumniRepository.save(alumni);
    }

    private void createAdmin(RegisterRequest request, User user) {
        Admin admin = new Admin();
        admin.setUser(user);
        admin.setName(request.getName());
        admin.setDepartment(request.getDepartment());
        admin.setEmail(user.getEmail());
        admin.setRole(user.getRole());
        admin.setVerificationStatus(User.VERIFICATION_APPROVED);
        admin.setIsActive(true);
        adminRepository.save(admin);
    }

    private AuthResponse createAuthResponse(User user) {
        String jwtToken = jwtUtil.generateToken(user);
        
        AuthResponse response = new AuthResponse();
        response.setToken(jwtToken);
        
        String role = user.getRole();
        String email = user.getEmail();
        
        response.setRole(role);
        response.setEmail(email);
        
        return response;
    }
}
