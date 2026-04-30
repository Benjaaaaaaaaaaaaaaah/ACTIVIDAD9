package com.example.actividad9.repository;

import com.example.actividad9.models.Productor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProductorRepository extends JpaRepository<Productor, Long> {


    Optional<Productor> findByCuit(String cuit);


    Optional<Productor> findByNombre(String nombre);
}