package com.felipevc.ticketsApi.dto.ticket;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TicketPriorityResponseDTO {
    private Long id;
    private String type;
    private int manualPriority;
    private LocalDateTime createdAt;
    private String username;
    private int calculatedPriority;
}
