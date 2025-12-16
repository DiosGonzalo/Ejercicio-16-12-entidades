package com.salesianostriana.dam.ejercicioEntidades.repositorys;

import com.salesianostriana.dam.ejercicioEntidades.entidades.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketRepository extends JpaRepository<Ticket,Long> {
}
