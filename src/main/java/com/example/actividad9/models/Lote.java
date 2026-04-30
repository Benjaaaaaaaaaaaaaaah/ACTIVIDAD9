package com.example.actividad9.models;

import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "lote")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Lote {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Integer numero;

    @Column(nullable = false)
    private Double superficie;


    @ManyToOne
    @JoinColumn(name = "campo_id", nullable = false)
    private Campo campo;


    @ManyToOne
    @JoinColumn(name = "suelo_id", nullable = false)
    private Suelo suelo;


    @OneToMany(mappedBy = "lote", cascade = CascadeType.ALL)
    private List<Siembra> siembras = new ArrayList<>();
}