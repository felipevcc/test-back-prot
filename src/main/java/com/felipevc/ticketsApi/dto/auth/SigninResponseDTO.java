package com.felipevc.ticketsApi.dto.auth;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SigninResponseDTO {
    private String token;
    private Long userId;
    private String email;
    private String username;
    private String firstName;
    private String lastName;
}
