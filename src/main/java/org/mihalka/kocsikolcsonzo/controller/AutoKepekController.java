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

// AutoKepekController: kezeli a kedvenc autók képeinek CRUD műveleteit
@RestController
@RequestMapping("/api/auto_kepek")
@AllArgsConstructor
public class AutoKepekController {

    // AutoKepekService: az autók képeinek üzleti logikáját kezeli
    private final AutoKepekService autoKepekService;

    // CREATE: új autókép létrehozása
    // DTO-ban érkezik a kép adata
    // Visszatér: 201 Created, ha sikeres
    @PostMapping("/keszites")
    public ResponseEntity<Void> autoKepLetrehozas(@Valid @RequestBody AutoKepLetrehozasDto dto){
        autoKepekService.autoKepLetrehozas(dto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    // READ: az összes autókép lekérése
    // Visszatér: lista DTO objektumokkal
    @GetMapping("/listazas")
    public ResponseEntity<List<AutoKepListazasDto>> autoKepekListazas() {
        return ResponseEntity.ok(autoKepekService.autoKepListazas());
    }

    // UPDATE: meglévő autókép módosítása ID alapján
    // DTO tartalmazza a módosított adatokat
    // Visszatér: 204 No Content, ha sikeres
    @PutMapping("/modositas/{id}")
    public ResponseEntity<Void> autoKepModositas(@PathVariable Long id, @Valid @RequestBody AutoKepModositasDto dto) {
        autoKepekService.autoKepModositas(id, dto);
        return ResponseEntity.noContent().build();
    }

    // DELETE: autókép törlése ID alapján
    // Visszatér: 204 No Content, ha sikeres
    @DeleteMapping("/torles/{id}")
    public ResponseEntity<Void> autoKepTorles(@PathVariable Long id) {
        autoKepekService.autoKepTorles(id);
        return ResponseEntity.noContent().build();
    }
}
