package com.salesianostriana.dam.ejercicioEntidades.repositorys;

import com.salesianostriana.dam.ejercicioEntidades.entidades.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface  EventRepository extends JpaRepository<Event,Long> {
}
