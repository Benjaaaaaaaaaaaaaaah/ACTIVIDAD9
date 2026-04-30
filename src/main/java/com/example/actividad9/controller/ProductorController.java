package com.example.actividad9.controller;

import com.example.actividad9.dto.ProductorDTO;
import com.example.actividad9.service.ProductorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productores")
@RequiredArgsConstructor
public class ProductorController {

    private final ProductorService productorService;

    @GetMapping
    public ResponseEntity<List<ProductorDTO>> findAll() {
        return ResponseEntity.ok(productorService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductorDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(productorService.findById(id));
    }

    @GetMapping("/cuit/{cuit}")
    public ResponseEntity<ProductorDTO> findByCuit(@PathVariable String cuit) {
        return productorService.findByCuit(cuit)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ProductorDTO> save(@RequestBody ProductorDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(productorService.save(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductorDTO> update(@PathVariable Long id, @RequestBody ProductorDTO dto) {
        return ResponseEntity.ok(productorService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        productorService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}