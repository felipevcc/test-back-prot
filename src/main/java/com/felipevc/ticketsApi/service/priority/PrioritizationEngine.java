package com.felipevc.ticketsApi.service.priority;

import com.felipevc.ticketsApi.entity.Ticket;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PrioritizationEngine {

    private final List<TicketPriorityRule> rules;

    public PrioritizationEngine(List<TicketPriorityRule> rules) {
        this.rules = rules;
    }

    public int calculate(Ticket ticket) {
        return rules.stream()
                .mapToInt(rule -> rule.apply(ticket))
                .sum();
    }
}
