package com.example.actividad9.models;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "siembra")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Siembra {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDate fechaInicio;

    @Column(nullable = false)
    private String estado;

    
    @ManyToOne
    @JoinColumn(name = "lote_id", nullable = false)
    private Lote lote;


    @ManyToOne
    @JoinColumn(name = "cultivo_id", nullable = false)
    private Cultivo cultivo;

    @ManyToMany
    @JoinTable(
        name = "siembra_agroquimico",
        joinColumns = @JoinColumn(name = "siembra_id"),
        inverseJoinColumns = @JoinColumn(name = "agroquimico_id")
    )
    private List<Agroquimico> agroquimicos = new ArrayList<>();
}