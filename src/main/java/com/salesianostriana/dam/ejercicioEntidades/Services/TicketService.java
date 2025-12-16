package com.salesianostriana.dam.ejercicioEntidades.Services;

import com.salesianostriana.dam.ejercicioEntidades.entidades.Ticket;
import com.salesianostriana.dam.ejercicioEntidades.repositorys.TicketRepository;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class TicketService {
    private TicketRepository ticketRepository;

    public List<Ticket> listarTicketsEvento(Long eventId){
        return ticketRepository.findAll()
                .stream()
                .filter(n -> n.getEvent().getId().equals(eventId))
                .toList();
    }
}
