package org.example.entidades;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor

@Table(name = "paciente")
public class Paciente {
    @Id
    private int id;

    @Column(nullable = false, unique = true)
    private LocalDate fecha_nacimiento;

    private String direccion;
}
