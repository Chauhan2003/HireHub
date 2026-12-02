package com.hirehub.service;

import com.hirehub.constant.Constant;
import com.hirehub.dto.GenericResponse;
import com.hirehub.dto.LoginRequest;
import com.hirehub.dto.auth.AuthResponse;
import com.hirehub.dto.auth.RegisterRequest;
import com.hirehub.entity.CandidateProfile;
import com.hirehub.entity.User;
import com.hirehub.enums.Role;
import com.hirehub.repository.CandidateProfileRepository;
import com.hirehub.repository.UserRepository;
import com.hirehub.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final CandidateProfileRepository candidateProfileRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository, CandidateProfileRepository candidateProfileRepository,
                       PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepository = userRepository;
        this.candidateProfileRepository = candidateProfileRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @Transactional
    public GenericResponse<AuthResponse> register(RegisterRequest request) {

        if (request.getRole().equals(Role.ADMIN)) {
            return new GenericResponse<>(Constant.ERROR, "ADMIN accounts cannot be registered", null);
        }

        if (request.getRole() != Role.CANDIDATE && request.getRole() != Role.RECRUITER) {
            return new GenericResponse<>(Constant.ERROR, "Role must be CANDIDATE or RECRUITER", null);
        }

        String email = request.getEmail().trim().toLowerCase();
        User user = userRepository.findByEmail(email).orElse(null);
        if (user != null) {
            return new GenericResponse<>(Constant.FAILED, "User already exist", null);
        }

        User newUser = new User();
        newUser.setFullName(request.getFullName().trim());
        newUser.setEmail(email);
        newUser.setRole(request.getRole());

        String encryptedPassword = passwordEncoder.encode(request.getPassword());
        newUser.setPassword(encryptedPassword);

        newUser = userRepository.save(newUser);

        if (request.getRole() == Role.CANDIDATE) {
            CandidateProfile candidateProfile = new CandidateProfile();
            candidateProfile.setUser(newUser);
            candidateProfileRepository.save(candidateProfile);
        }

        String accessToken = jwtService.generateToken(newUser);

        return new GenericResponse<>(Constant.SUCCESS, "User register successfully",
                new AuthResponse(newUser.getId(), newUser.getFullName(), newUser.getEmail(), newUser.getRole(), accessToken));
    }

    public GenericResponse<AuthResponse> login(LoginRequest request) {

        String email = request.getEmail().trim().toLowerCase();
        User user = userRepository.findByEmail(email).orElse(null);
        if (user == null) {
            return new GenericResponse<>(Constant.FAILED, "User not found", null);
        }

        if (!user.isEnabled()) {
            return new GenericResponse<>(Constant.FAILED, "Your account has been disabled. Please contact support", null);
        }

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            return new GenericResponse<>(Constant.FAILED, "Incorrect email or password", null);
        }

        String accessToken = jwtService.generateToken(user);
        return new GenericResponse<>(Constant.SUCCESS, "User login successfully",
                new AuthResponse(user.getId(), user.getFullName(), user.getEmail(), user.getRole(), accessToken));
    }
}
