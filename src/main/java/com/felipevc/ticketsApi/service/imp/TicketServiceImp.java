package com.felipevc.ticketsApi.service.imp;

import com.felipevc.ticketsApi.dto.ticket.CreateTicketRequestDTO;
import com.felipevc.ticketsApi.dto.ticket.PaginatedResponseDTO;
import com.felipevc.ticketsApi.dto.ticket.TicketPriorityResponseDTO;
import com.felipevc.ticketsApi.dto.ticket.TicketResponseDTO;
import com.felipevc.ticketsApi.entity.Ticket;
import com.felipevc.ticketsApi.entity.User;
import com.felipevc.ticketsApi.mapper.TicketMapper;
import com.felipevc.ticketsApi.repository.TicketRepository;
import com.felipevc.ticketsApi.service.TicketService;
import com.felipevc.ticketsApi.service.UserService;
import com.felipevc.ticketsApi.service.priority.PrioritizationEngine;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TicketServiceImp implements TicketService {

    private final TicketRepository ticketRepository;
    private final TicketMapper ticketMapper;
    private final UserService userService;
    private final PrioritizationEngine prioritizationEngine;

    public TicketResponseDTO createTicket(CreateTicketRequestDTO ticketRequest) {
        User user = userService.getAuthenticatedUser();
        Ticket ticket = ticketMapper.createDTOToEntity(ticketRequest);
        ticket.setUser(user);
        Ticket savedTicket = ticketRepository.save(ticket);
        return ticketMapper.toDTO(savedTicket);
    }

    public PaginatedResponseDTO<TicketResponseDTO> listTickets(int page, int pageSize) {
        Page<Ticket> ticketsPage = ticketRepository.findAll(PageRequest.of(page, pageSize));
        List<TicketResponseDTO> ticketPageList = ticketMapper.toDTOList(ticketsPage.getContent());

        return new PaginatedResponseDTO<>(
                ticketPageList,
                ticketsPage.getNumber(),
                ticketsPage.getSize(),
                ticketsPage.getTotalElements(),
                ticketsPage.getTotalPages()
        );
    }

    public PaginatedResponseDTO<TicketPriorityResponseDTO> listTicketsByPriority(int page, int pageSize) {
        List<TicketPriorityResponseDTO> sortedTickets = ticketRepository.findAll().stream()
                .map(ticket -> {
                    TicketPriorityResponseDTO dto = ticketMapper.toPriorityDTO(ticket);
                    dto.setCalculatedPriority(prioritizationEngine.calculate(ticket));
                    return dto;
                })
                .sorted((a, b) -> Integer.compare(b.getCalculatedPriority(), a.getCalculatedPriority()))
                .toList();

        // Manual pagination
        int totalItems = sortedTickets.size();
        int totalPages = (int) Math.ceil((double) totalItems / pageSize);
        int fromIndex = Math.min(page * pageSize, totalItems);
        int toIndex = Math.min(fromIndex + pageSize, totalItems);

        List<TicketPriorityResponseDTO> pageContent = sortedTickets.subList(fromIndex, toIndex);

        return new PaginatedResponseDTO<>(
                pageContent,
                page,
                pageSize,
                totalItems,
                totalPages
        );
    }
}
