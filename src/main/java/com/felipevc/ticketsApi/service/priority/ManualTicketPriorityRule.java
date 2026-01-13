package com.felipevc.ticketsApi.service.priority;

import com.felipevc.ticketsApi.entity.Ticket;
import org.springframework.stereotype.Component;

@Component
public class ManualTicketPriorityRule implements TicketPriorityRule {

    @Override
    public int apply(Ticket ticket) {
        return ticket.getManualPriority();
    }
}
