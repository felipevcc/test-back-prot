package com.felipevc.ticketsApi.entity;

import lombok.Getter;

@Getter
public enum TicketType {
    INCIDENTE(5),
    REQUERIMIENTO(3),
    CONSULTA(1);

    private final int priority;

    TicketType(int priority) {
        this.priority = priority;
    }
}
