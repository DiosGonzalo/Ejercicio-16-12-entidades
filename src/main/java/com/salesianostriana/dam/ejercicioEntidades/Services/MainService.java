package com.salesianostriana.dam.ejercicioEntidades.Services;

import com.salesianostriana.dam.ejercicioEntidades.entidades.Attendee;
import com.salesianostriana.dam.ejercicioEntidades.entidades.Enums.Type;
import com.salesianostriana.dam.ejercicioEntidades.entidades.Ticket;
import com.salesianostriana.dam.ejercicioEntidades.repositorys.StaffAssigmentRepository;
import com.salesianostriana.dam.ejercicioEntidades.repositorys.TicketRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
@NoArgsConstructor
public class MainService {
    private StaffAssigmentRepository staffAssigmentRepository;
    private TicketRepository ticketRepository;



    public boolean validarRol(Attendee attendee){
        Map<Long, Type> idTipo = new HashMap<>();
        ticketRepository.findAll().stream()
                .forEach(n -> idTipo.put(n.getId(), n.getType()));

        List<Long> idTicketStaff = staffAssigmentRepository.findAll().stream().forEach(n -> n.getAttendee().getTickets().stream()
                        .forEach(g-> g.getId()));

        for (Long id : idTicketStaff){
        idTipo.forEach((clave, valor) ->{
            if( id.equals(clave)&& valor.equals("VIP")){
                return false;
            }
        });
        return true;
        }
    }
}
