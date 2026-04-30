package com.example.actividad9.service;

import com.example.actividad9.models.Cultivo;
import com.example.actividad9.models.Lote;
import com.example.actividad9.models.Siembra;
import com.example.actividad9.repository.CampoRepository;
import com.example.actividad9.repository.SiembraRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SiembraService {

    private final SiembraRepository siembraRepository;
    private final CampoRepository campoRepository;

    public List<Siembra> findAll() {
        return siembraRepository.findAll();
    }

    public Siembra findById(Long id) {
        return siembraRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Siembra no encontrada con id: " + id));
    }

    public List<Siembra> findByLoteId(Long loteId) {
        return siembraRepository.findByLoteId(loteId);
    }

    public List<Siembra> findByEstado(String estado) {
        return siembraRepository.findByEstado(estado);
    }

    public Siembra save(Siembra siembra, Lote lote, Cultivo cultivo) {
        siembra.setLote(lote);
        siembra.setCultivo(cultivo);
        return siembraRepository.save(siembra);
    }

    public Siembra update(Long id, Siembra siembraActualizada) {
        Siembra existente = findById(id);
        existente.setEstado(siembraActualizada.getEstado());
        existente.setFechaInicio(siembraActualizada.getFechaInicio());
        return siembraRepository.save(existente);
    }

    public void deleteById(Long id) {
        if (!siembraRepository.existsById(id)) {
            throw new RuntimeException("Siembra no encontrada con id: " + id);
        }
        siembraRepository.deleteById(id);
    }
}