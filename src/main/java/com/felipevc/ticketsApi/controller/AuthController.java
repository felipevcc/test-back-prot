package com.felipevc.ticketsApi.controller;

import com.felipevc.ticketsApi.config.security.JwtUtil;
import com.felipevc.ticketsApi.dto.auth.LoginRequestDTO;
import com.felipevc.ticketsApi.dto.auth.SigninResponseDTO;
import com.felipevc.ticketsApi.dto.auth.SignupRequestDTO;
import com.felipevc.ticketsApi.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Validated
public class AuthController {

    private final UserService userService;

    @PostMapping("/login")
    public ResponseEntity<SigninResponseDTO> login(@Valid @RequestBody LoginRequestDTO loginRequest) {
        SigninResponseDTO response = userService.login(loginRequest);
        return ResponseEntity.status(HttpStatus.OK).header(
                HttpHeaders.AUTHORIZATION,
                "Bearer " + response.getToken()
        ).body(response);
    }

    @PostMapping("/signup")
    public ResponseEntity<SigninResponseDTO> signup(@Valid @RequestBody SignupRequestDTO signupRequest) {
        SigninResponseDTO response = userService.signup(signupRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.signup(signupRequest));
    }

    @GetMapping("/isAuthenticated")
    public ResponseEntity<Void> isAuthenticated() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return ResponseEntity.status(HttpStatus.OK).build();
    }

}
