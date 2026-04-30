package com.example.actividad9.models;

import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "productor")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Productor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false, unique = true)
    private String cuit;

    @OneToOne(mappedBy = "productor", cascade = CascadeType.ALL)
    private PerfilProductor perfilProductor;

    @OneToMany(mappedBy = "productor", cascade = CascadeType.ALL)
    private List<Campo> campos = new ArrayList<>();
}