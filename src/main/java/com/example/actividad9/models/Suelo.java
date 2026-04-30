package com.example.actividad9.models;

import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "suelo")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Suelo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String tipo;

    @Column(nullable = false)
    private Double ph;


    @OneToMany(mappedBy = "suelo")
    private List<Lote> lotes = new ArrayList<>();
}