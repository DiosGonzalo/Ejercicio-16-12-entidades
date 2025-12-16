package com.salesianostriana.dam.ejercicioEntidades.entidades;

import com.salesianostriana.dam.ejercicioEntidades.entidades.Enums.Type;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(
        name = "TICKET",
        uniqueConstraints = @UniqueConstraint(
                name = "ATTENDEE_EVENT_TYPE",
                columnNames = {"attendee_id", "event_id", "ticket_type"}
        )
)
public class Ticket {
    @Id
    @GeneratedValue
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    private Event event;
    @Enumerated
    private Type type;
}
