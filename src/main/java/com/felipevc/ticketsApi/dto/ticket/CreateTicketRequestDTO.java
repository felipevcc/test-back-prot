package com.felipevc.ticketsApi.dto.ticket;

import com.felipevc.ticketsApi.entity.TicketType;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreateTicketRequestDTO {

    @NotNull(message = "El tipo de solicitud es requerido")
    private TicketType type;

    @Min(value = 1, message = "La prioridad debe ser entre 1 y 5")
    @Max(value = 5, message = "La prioridad debe ser entre 1 y 5")
    private int manualPriority;
}
