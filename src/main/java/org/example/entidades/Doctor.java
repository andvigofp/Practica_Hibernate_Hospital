package org.example.entidades;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor

@Table(name = "doctor")
public class Doctor {
    @Id
    private int id;

    @Column(nullable = false, unique = true)
    private String nombre;

    private String especialidad;

    private String telefono;
}
