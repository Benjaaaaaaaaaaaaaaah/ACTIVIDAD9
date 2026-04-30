package com.example.actividad9.controller;

import com.example.actividad9.models.Campo;
import com.example.actividad9.service.CampoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/campos")
@RequiredArgsConstructor
public class CampoController {

    private final CampoService campoService;

    @GetMapping
    public ResponseEntity<List<Campo>> findAll() {
        return ResponseEntity.ok(campoService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Campo> findById(@PathVariable Long id) {
        return ResponseEntity.ok(campoService.findById(id));
    }

    @GetMapping("/productor/{productorId}")
    public ResponseEntity<List<Campo>> findByProductorId(@PathVariable Long productorId) {
        return ResponseEntity.ok(campoService.findByProductorId(productorId));
    }

    @PostMapping("/productor/{productorId}")
    public ResponseEntity<Campo> save(@RequestBody Campo campo, @PathVariable Long productorId) {
        Campo nuevo = campoService.save(campo, productorId);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Campo> update(@PathVariable Long id, @RequestBody Campo campo) {
        return ResponseEntity.ok(campoService.update(id, campo));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        campoService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}