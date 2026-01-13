package com.felipevc.ticketsApi.service;

import com.felipevc.ticketsApi.dto.auth.LoginRequestDTO;
import com.felipevc.ticketsApi.dto.auth.SigninResponseDTO;
import com.felipevc.ticketsApi.dto.auth.SignupRequestDTO;
import com.felipevc.ticketsApi.entity.User;

public interface UserService {

    // Method to login in the system
    SigninResponseDTO login(LoginRequestDTO userData);

    // Method to register a new user in the system
    SigninResponseDTO signup(SignupRequestDTO userData);

    User getAuthenticatedUser();
}
