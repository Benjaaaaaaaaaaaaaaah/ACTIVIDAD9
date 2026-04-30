package com.example.actividad9.repository;

import com.example.actividad9.models.Siembra;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SiembraRepository extends JpaRepository<Siembra, Long> {


    List<Siembra> findByLoteId(Long loteId);


    List<Siembra> findByEstado(String estado);


    List<Siembra> findByCultivoId(Long cultivoId);
}