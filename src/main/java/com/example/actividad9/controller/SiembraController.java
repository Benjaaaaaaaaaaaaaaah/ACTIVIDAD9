package com.example.actividad9.controller;

import com.example.actividad9.models.Siembra;
import com.example.actividad9.service.SiembraService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/siembras")
@RequiredArgsConstructor
public class SiembraController {

    private final SiembraService siembraService;

    @GetMapping
    public ResponseEntity<List<Siembra>> findAll() {
        return ResponseEntity.ok(siembraService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Siembra> findById(@PathVariable Long id) {
        return ResponseEntity.ok(siembraService.findById(id));
    }


    @GetMapping("/lote/{loteId}")
    public ResponseEntity<List<Siembra>> findByLoteId(@PathVariable Long loteId) {
        return ResponseEntity.ok(siembraService.findByLoteId(loteId));
    }


    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<Siembra>> findByEstado(@PathVariable String estado) {
        return ResponseEntity.ok(siembraService.findByEstado(estado));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Siembra> update(@PathVariable Long id, @RequestBody Siembra siembra) {
        return ResponseEntity.ok(siembraService.update(id, siembra));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        siembraService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}