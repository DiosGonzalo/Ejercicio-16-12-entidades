package com.salesianostriana.dam.ejercicioEntidades.Services;


import com.salesianostriana.dam.ejercicioEntidades.entidades.Event;
import com.salesianostriana.dam.ejercicioEntidades.entidades.Venue;
import com.salesianostriana.dam.ejercicioEntidades.repositorys.EventRepository;
import com.salesianostriana.dam.ejercicioEntidades.repositorys.OrganizerRespository;
import com.salesianostriana.dam.ejercicioEntidades.repositorys.VenueRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@AllArgsConstructor
@Service
public class EventService {
    private VenueRepository venueRepository;
    private OrganizerRespository organizerRespository;
    private EventRepository eventRepository;

    public Event crearEvento(Event event) throws NoSuchFieldException {
       Event newEvent= Event.builder()
                .venue(venueRepository.findById(event.getVenue().getId()).orElseThrow(NoSuchFieldException::new))
                .organizer((organizerRespository.findById(event.getOrganizer().getId()).orElseThrow(NoSuchFieldException::new)))
                .build();

       return eventRepository.save(newEvent);
    }

    public List<Event>  eventsVenue(Long venueId){
     Venue venue = venueRepository.findById(venueId).orElseThrow(NoSuchElementException::new);
     return venue.getEventos();
    }

}
