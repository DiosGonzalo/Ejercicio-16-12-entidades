package com.salesianostriana.dam.ejercicioEntidades.entidades;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class StaffAssignment_PK implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    private long eventId;
    private long attendeeId;

}
