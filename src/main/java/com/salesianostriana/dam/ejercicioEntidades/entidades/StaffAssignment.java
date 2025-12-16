package com.salesianostriana.dam.ejercicioEntidades.entidades;

import com.salesianostriana.dam.ejercicioEntidades.entidades.Enums.Role;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Time;
import java.sql.Timestamp;

@Builder
@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class StaffAssignment {

   @EmbeddedId
   private StaffAssignment_PK pk = new StaffAssignment_PK();

    public StaffAssignment(Attendee i, Event e){
        this.attendee = i;
        this.event = e;
    }

    @ManyToOne
    @MapsId("attendeeId")
    @JoinColumn(name = "attende_id")
    private Attendee attendee;

    @ManyToOne
    @MapsId("eventId")
    @JoinColumn(name = "event_id")
    private Event event;

    @Enumerated
    private Role role;
    private Timestamp shiftStart;
    private Timestamp shiftEnd;
    private boolean paid;

}
