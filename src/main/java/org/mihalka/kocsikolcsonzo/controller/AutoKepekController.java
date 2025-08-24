package org.mihalka.kocsikolcsonzo.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.mihalka.kocsikolcsonzo.model.dto.AutoKepLetrehozasDto;
import org.mihalka.kocsikolcsonzo.model.dto.AutoKepListazasDto;
import org.mihalka.kocsikolcsonzo.model.dto.AutoKepModositasDto;
import org.mihalka.kocsikolcsonzo.service.AutoKepekService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auto_kepek")
@AllArgsConstructor
public class AutoKepekController {
private final AutoKepekService autoKepekService;

    @PostMapping("/keszites")
    public ResponseEntity<Void> autoKepLetrehozas(@Valid @RequestBody AutoKepLetrehozasDto dto){
        autoKepekService.autoKepLetrehozas(dto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    // READ (lista)
    @GetMapping("/listazas")
    public ResponseEntity<List<AutoKepListazasDto>> autoKepekListazas() {
        return ResponseEntity.ok(autoKepekService.autoKepListazas());
    }

    @PutMapping("/modositas/{id}")
    public ResponseEntity<Void> autoKepModositas(@PathVariable Long id, @Valid @RequestBody AutoKepModositasDto dto) {
        autoKepekService.autoKepModositas(id, dto);
        return ResponseEntity.noContent().build();
    }

    // DELETE
    @DeleteMapping("/torles/{id}")
    public ResponseEntity<Void> autoKepTorles(@PathVariable Long id) {
        autoKepekService.autoKepTorles(id);
        return ResponseEntity.noContent().build();
    }


}
