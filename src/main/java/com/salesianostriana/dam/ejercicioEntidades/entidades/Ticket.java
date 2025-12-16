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
public class Ticket {
    @Id
    @GeneratedValue
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    private Event event;
    @Enumerated
    private Type type;
}
