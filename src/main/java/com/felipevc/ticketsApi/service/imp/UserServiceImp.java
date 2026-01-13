package com.felipevc.ticketsApi.service.imp;

import com.felipevc.ticketsApi.config.security.JwtUtil;
import com.felipevc.ticketsApi.dto.auth.LoginRequestDTO;
import com.felipevc.ticketsApi.dto.auth.SigninResponseDTO;
import com.felipevc.ticketsApi.dto.auth.SignupRequestDTO;
import com.felipevc.ticketsApi.entity.User;
import com.felipevc.ticketsApi.mapper.UserMapper;
import com.felipevc.ticketsApi.repository.UserRepository;
import com.felipevc.ticketsApi.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImp implements UserService {

    @Autowired
    UserRepository userRepository;

    @Autowired
    JwtUtil jwtUtil;

    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired

    BCryptPasswordEncoder passwordEncoder;

    @Autowired

    UserMapper userMapper;

    @Override
    public SigninResponseDTO login(LoginRequestDTO loginRequest) {
        // Auth
        UsernamePasswordAuthenticationToken authToken =
                new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword());
        Authentication auth = authenticationManager.authenticate(authToken);

        // Generates token
        String jwt = jwtUtil.create(loginRequest.getEmail());

        User user = userRepository.findByEmail(loginRequest.getEmail());
        return SigninResponseDTO.builder()
                .token(jwt)
                .userId(user.getUserId())
                .email(user.getEmail())
                .username(user.getUsername())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .build();
    }

    @Override
    public SigninResponseDTO signup(SignupRequestDTO signupRequest) {
        if (userRepository.existsByUsername(signupRequest.getUsername())) {
            throw new RuntimeException("El nombre de usuario ya existe");
        }
        if (userRepository.existsByEmail(signupRequest.getEmail())) {
            throw new RuntimeException("El correo ya está registrado");
        }

        // Creates user
        User user = userMapper.signupRequestToUser(signupRequest);
        user.setPasswordHash(passwordEncoder.encode(signupRequest.getPassword()));

        userRepository.save(user);

        // Login
        LoginRequestDTO loginRequest = new LoginRequestDTO(signupRequest.getEmail(), signupRequest.getPassword());
        return login(loginRequest);
    }

    @Override
    public User getAuthenticatedUser() {
        // Get the current authentication of the security context
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        // Get the email of the authenticated user
        String userEmail = authentication.getName();
        return userRepository.findByEmail(userEmail);
    }
}
