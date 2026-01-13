package org.example.entidades;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RecibePK implements Serializable {
    private int id_paciente;
    private int tratamiento_id;
    private LocalDate fecha_inicio;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        RecibePK recibePK = (RecibePK) o;
        return id_paciente == recibePK.id_paciente && tratamiento_id == recibePK.tratamiento_id && Objects.equals(fecha_inicio, recibePK.fecha_inicio);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id_paciente, tratamiento_id, fecha_inicio);
    }
}
