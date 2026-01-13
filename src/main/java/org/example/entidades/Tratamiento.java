package org.example.entidades;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor

@Table(name = "tratamiento")
public class Tratamiento {
    @Id
    private int id;

    @Column(nullable = false, unique = true)
    private String tipo;

    private BigDecimal costo;
}
