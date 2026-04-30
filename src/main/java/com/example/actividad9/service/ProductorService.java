package com.example.actividad9.service;

import com.example.actividad9.dto.ProductorDTO;
import com.example.actividad9.models.Productor;
import com.example.actividad9.repository.ProductorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductorService {

    private final ProductorRepository productorRepository;

    private ProductorDTO toDTO(Productor productor) {
        ProductorDTO dto = new ProductorDTO();
        dto.setId(productor.getId());
        dto.setNombre(productor.getNombre());
        dto.setCuit(productor.getCuit());
        return dto;
    }

    private Productor toEntity(ProductorDTO dto) {
        Productor productor = new Productor();
        productor.setNombre(dto.getNombre());
        productor.setCuit(dto.getCuit());
        return productor;
    }

    public List<ProductorDTO> findAll() {
        return productorRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public ProductorDTO findById(Long id) {
        return toDTO(findEntityById(id));
    }

    public Productor findEntityById(Long id) {
        return productorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Productor no encontrado con id: " + id));
    }

    public Optional<ProductorDTO> findByCuit(String cuit) {
        return productorRepository.findByCuit(cuit).map(this::toDTO);
    }

    public ProductorDTO save(ProductorDTO dto) {
        Productor nuevo = toEntity(dto);
        return toDTO(productorRepository.save(nuevo));
    }

    public ProductorDTO update(Long id, ProductorDTO dto) {
        Productor existente = findEntityById(id);
        existente.setNombre(dto.getNombre());
        existente.setCuit(dto.getCuit());
        return toDTO(productorRepository.save(existente));
    }

    public void deleteById(Long id) {
        if (!productorRepository.existsById(id)) {
            throw new RuntimeException("Productor no encontrado con id: " + id);
        }
        productorRepository.deleteById(id);
    }
}