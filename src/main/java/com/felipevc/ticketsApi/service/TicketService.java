package com.felipevc.ticketsApi.service;

import com.felipevc.ticketsApi.dto.ticket.CreateTicketRequestDTO;
import com.felipevc.ticketsApi.dto.ticket.PaginatedResponseDTO;
import com.felipevc.ticketsApi.dto.ticket.TicketPriorityResponseDTO;
import com.felipevc.ticketsApi.dto.ticket.TicketResponseDTO;

import java.util.List;

public interface TicketService {

    TicketResponseDTO createTicket(CreateTicketRequestDTO ticketRequest);

    PaginatedResponseDTO<TicketResponseDTO> listTickets(int page, int pageSize);

    PaginatedResponseDTO<TicketPriorityResponseDTO> listTicketsByPriority(int page, int pageSize);
}
