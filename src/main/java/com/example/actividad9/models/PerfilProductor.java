package com.example.actividad9.models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "perfil_productor")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class PerfilProductor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String contactoEmergencia;

    @Column
    private String observaciones;

    @OneToOne
    @JoinColumn(name = "productor_id", nullable = false)
    private Productor productor;
}