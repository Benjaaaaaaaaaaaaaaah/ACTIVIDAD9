package com.example.actividad9.service;

import com.example.actividad9.models.Campo;
import com.example.actividad9.models.Productor;
import com.example.actividad9.repository.CampoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CampoService {

    private final CampoRepository campoRepository;
    private final ProductorService productorService;

    public List<Campo> findAll() {
        return campoRepository.findAll();
    }

    public Campo findById(Long id) {
        return campoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Campo no encontrado con id: " + id));
    }

    public List<Campo> findByProductorId(Long productorId) {
        return campoRepository.findByProductorId(productorId);
    }

    public Campo save(Campo campo, Long productorId) {
        Productor productor = productorService.findEntityById(productorId);
        campo.setProductor(productor);
        return campoRepository.save(campo);
    }

    public Campo update(Long id, Campo campoActualizado) {
        Campo existente = findById(id);
        existente.setNombre(campoActualizado.getNombre());
        existente.setHectareasTotales(campoActualizado.getHectareasTotales());
        return campoRepository.save(existente);
    }

    public void deleteById(Long id) {
        if (!campoRepository.existsById(id)) {
            throw new RuntimeException("Campo no encontrado con id: " + id);
        }
        campoRepository.deleteById(id);
    }
}