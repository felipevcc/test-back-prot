package com.felipevc.ticketsApi.service.priority;

import com.felipevc.ticketsApi.entity.Ticket;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.LocalDateTime;

@Component
public class ElapsedTimeRuleTicket implements TicketPriorityRule {

    @Override
    public int apply(Ticket ticket) {
        long days = Duration.between(
                ticket.getCreatedAt(), LocalDateTime.now()
        ).toDays();
        return (int) days;
    }
}
