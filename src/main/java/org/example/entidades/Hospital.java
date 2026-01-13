package org.example.entidades;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor

@Table(name = "hospital")
public class Hospital {
    @Id
    private int id;

    @Column(nullable = false, unique = true)
    private String nombre;

    private String ubicacion;
}
