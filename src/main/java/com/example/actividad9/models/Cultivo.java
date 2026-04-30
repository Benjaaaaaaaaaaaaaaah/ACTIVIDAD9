package com.example.actividad9.models;

import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "cultivo")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Cultivo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String tipoGrano;


    @OneToMany(mappedBy = "cultivo")
    private List<Siembra> siembras = new ArrayList<>();
}