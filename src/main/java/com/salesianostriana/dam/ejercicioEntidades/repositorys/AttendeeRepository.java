package com.salesianostriana.dam.ejercicioEntidades.repositorys;

import com.salesianostriana.dam.ejercicioEntidades.entidades.Attendee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AttendeeRepository extends JpaRepository<Attendee,Long> {
}
