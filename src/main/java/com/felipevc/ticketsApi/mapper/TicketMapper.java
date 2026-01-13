package com.felipevc.ticketsApi.mapper;

import com.felipevc.ticketsApi.dto.ticket.CreateTicketRequestDTO;
import com.felipevc.ticketsApi.dto.ticket.TicketPriorityResponseDTO;
import com.felipevc.ticketsApi.dto.ticket.TicketResponseDTO;
import com.felipevc.ticketsApi.entity.Ticket;
import lombok.RequiredArgsConstructor;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

// @Mapper(componentModel = "spring")
@Component
@RequiredArgsConstructor
public class TicketMapper {

    private final ModelMapper modelMapper;

    // Ticket request -> Ticket entity
    public Ticket createDTOToEntity(CreateTicketRequestDTO dto) {
        return modelMapper.map(dto, Ticket.class);
    }

    // Ticket -> TicketResponseDTO
    public TicketResponseDTO toDTO(Ticket ticket) {
        TicketResponseDTO dto = modelMapper.map(ticket, TicketResponseDTO.class);
        dto.setUsername(ticket.getUser().getUsername()); // manual mapping
        dto.setType(ticket.getType().name()); // enum -> String
        return dto;
    }

    public List<TicketResponseDTO> toDTOList(List<Ticket> tickets) {
        return tickets.stream().map(this::toDTO).collect(Collectors.toList());
    }

    // Ticket -> TicketPriorityResponseDTO
    public TicketPriorityResponseDTO toPriorityDTO(Ticket ticket) {
        TicketPriorityResponseDTO dto = modelMapper.map(ticket, TicketPriorityResponseDTO.class);
        dto.setUsername(ticket.getUser().getUsername());
        dto.setType(ticket.getType().name());
        return dto; // Calculated priority se setea en el service
    }

    public List<TicketPriorityResponseDTO> toPriorityDTOList(List<Ticket> tickets) {
        return tickets.stream().map(this::toPriorityDTO).collect(Collectors.toList());
    }

    /*
    // Ticket request to ticket entity
    @Mapping(target = "user", ignore = true)
    Ticket ticketCreateRequestDTOToTicket(CreateTicketRequestDTO dto);

    // Ticket List
    @Mapping(source = "user.username", target = "username")
    @Mapping(source = "type", target = "type")
    TicketResponseDTO ticketToTicketResponseDTO(Ticket ticket);
    List<TicketResponseDTO> ticketsToTicketResponseDTOs(List<Ticket> tickets);

    // Ticket list with calculated priority
    @Mapping(source = "user.username", target = "username")
    @Mapping(source = "type", target = "type")
    @Mapping(target = "calculatedPriority", ignore = true) // Calculates in the service
    TicketPriorityResponseDTO ticketToTicketPriorityResponseDTO(Ticket ticket);
    List<TicketPriorityResponseDTO> ticketsToTicketPriorityResponseDTOs(List<Ticket> tickets);*/
}
