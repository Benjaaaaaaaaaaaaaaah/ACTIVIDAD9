package com.example.actividad9.models;

import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "agroquimico")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Agroquimico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String composicion;

    @ManyToMany(mappedBy = "agroquimicos")
    private List<Siembra> siembras = new ArrayList<>();
}