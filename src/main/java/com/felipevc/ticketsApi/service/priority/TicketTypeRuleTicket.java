package com.felipevc.ticketsApi.service.priority;

import com.felipevc.ticketsApi.entity.Ticket;
import org.springframework.stereotype.Component;

@Component
public class TicketTypeRuleTicket implements TicketPriorityRule {

    @Override
    public int apply(Ticket ticket) {
        return ticket.getType().getPriority();
    }
}
