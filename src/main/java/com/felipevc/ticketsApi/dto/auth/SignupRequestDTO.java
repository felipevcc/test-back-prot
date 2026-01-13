package com.felipevc.ticketsApi.dto.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SignupRequestDTO {

    @NotBlank(message = "El nombre de usuario es requerido")
    @Size(min = 3, max = 45, message = "El username debe tener entre 3 y 45 caracteres")
    private String username;

    @NotBlank(message = "El nombre es requerido")
    @Size(max = 45)
    private String firstName;

    @NotBlank(message = "El apellido es requerido")
    @Size(max = 45)
    private String lastName;

    @Email(message = "Email inválido")
    @NotBlank(message = "El correo es requerido")
    private String email;

    @NotBlank(message = "La contraseña es requerida")
    @Size(min = 6, message = "La contraseña debe tener al menos 6 caracteres")
    private String password;
}
