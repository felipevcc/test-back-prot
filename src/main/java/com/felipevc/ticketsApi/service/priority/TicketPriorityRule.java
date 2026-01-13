package com.felipevc.ticketsApi.service.priority;

import com.felipevc.ticketsApi.entity.Ticket;

public interface TicketPriorityRule {
    int apply(Ticket ticket);
}
