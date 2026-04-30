package com.example.actividad9.models;

import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "campo")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Campo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private Double hectareasTotales;

    @ManyToOne
    @JoinColumn(name = "productor_id", nullable = false)
    private Productor productor;

    @OneToMany(mappedBy = "campo", cascade = CascadeType.ALL)
    private List<Lote> lotes = new ArrayList<>();
}