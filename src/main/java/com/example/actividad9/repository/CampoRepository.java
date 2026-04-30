package com.example.actividad9.repository;

import com.example.actividad9.models.Campo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CampoRepository extends JpaRepository<Campo, Long> {

    List<Campo> findByProductorId(Long productorId);

    List<Campo> findByHectareasTotalesGreaterThan(Double hectareas);
}