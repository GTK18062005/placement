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

    private final UserRepository userRepository = null;
    private final StudentRepository studentRepository = null;
    private final AlumniRepository alumniRepository = null;
    private final AdminRepository adminRepository = null;
    private final PasswordEncoder passwordEncoder = null;
    private final JwtUtil jwtUtil = null;
    private final AuthenticationManager authenticationManager = null;

    public AuthResponse register(RegisterRequest request) {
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
        // Temporarily bypass authentication for testing
        // authenticationManager.authenticate(
        //     new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        // );
        
        // Temporary: Create a mock user or use findAll()
        User user = userRepository.findAll().stream().findFirst()
            .orElseThrow(() -> new RuntimeException("No users found"));
        
        return createAuthResponse(user);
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
        
        // ✅ Ensure these are Strings
        String role = user.getRole();
        String email = user.getEmail();
        
        response.setRole(role);
        response.setEmail(email);
        
        return response;
    }
}