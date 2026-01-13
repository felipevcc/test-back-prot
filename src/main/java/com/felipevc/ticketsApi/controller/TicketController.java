package com.felipevc.ticketsApi.controller;

import com.felipevc.ticketsApi.dto.ticket.CreateTicketRequestDTO;
import com.felipevc.ticketsApi.dto.ticket.PaginatedResponseDTO;
import com.felipevc.ticketsApi.dto.ticket.TicketPriorityResponseDTO;
import com.felipevc.ticketsApi.dto.ticket.TicketResponseDTO;
import com.felipevc.ticketsApi.service.TicketService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tickets")
public class TicketController {

    @Autowired
    TicketService ticketService;

    @GetMapping("/getAll")
    public ResponseEntity<PaginatedResponseDTO<TicketResponseDTO>> getAll(
            @RequestParam(name = "page", required = false, defaultValue = "1") Integer page,
            @RequestParam(name = "pageSize", required = false, defaultValue = "10") Integer pageSize
    ) {
        PaginatedResponseDTO<TicketResponseDTO> response =
                ticketService.listTickets(page, pageSize);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/prioritized")
    public ResponseEntity<PaginatedResponseDTO<TicketPriorityResponseDTO>> getPrioritized(
            @RequestParam(name = "page", required = false, defaultValue = "1") Integer page,
            @RequestParam(name = "pageSize", required = false, defaultValue = "10") Integer pageSize
    ) {
        PaginatedResponseDTO<TicketPriorityResponseDTO> response =
                ticketService.listTicketsByPriority(page, pageSize);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PostMapping("/create")
    public ResponseEntity<TicketResponseDTO> createTicket(@RequestBody CreateTicketRequestDTO ticketRequest) {
        TicketResponseDTO response = ticketService.createTicket(ticketRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

}
