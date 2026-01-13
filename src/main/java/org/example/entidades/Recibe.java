package org.example.entidades;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor

@Table(name = "recibe")
public class Recibe {
    @EmbeddedId
    private RecibePK id;

    private LocalDate fecha_fin;
}
