package org.mihalka.kocsikolcsonzo.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.mihalka.kocsikolcsonzo.model.dto.AutoMarkaLetrhozasDto;
import org.mihalka.kocsikolcsonzo.model.dto.AutoMarkaListazasDto;
import org.mihalka.kocsikolcsonzo.model.dto.AutoMarkaModositasDto;
import org.mihalka.kocsikolcsonzo.service.AutoMarkaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// AutoMarkaController: kezeli az autó márkák CRUD műveleteit
@RestController
@RequestMapping("/api/auto_marka")
@AllArgsConstructor
public class AutoMarkaController {

    // AutoMarkaService: az autó márkák üzleti logikáját kezeli
    private final AutoMarkaService autoMarkaService;

    // CREATE: új autó márka létrehozása
    // DTO tartalmazza a márka nevét
    // Visszatér: 201 Created, ha sikeres
    @PostMapping("/keszites")
    public ResponseEntity<Void> autoMarkaLetrehozas(@Valid @RequestBody AutoMarkaLetrhozasDto dto){
        autoMarkaService.autoMarkaLetrehozas(dto);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    // READ: az összes autó márka lekérése
    // Visszatér: lista DTO objektumokkal
    @GetMapping("/listazas")
    public ResponseEntity<List<AutoMarkaListazasDto>> autoMarkaListazas(){
        return ResponseEntity.ok(autoMarkaService.autoMarkaListazas());
    }

    // DELETE: autó márka törlése ID alapján
    // Visszatér: 204 No Content, ha sikeres
    // Csak adminok érhetik el (@PreAuthorize)
    @DeleteMapping("/torles/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> autoMarkaTorles(@PathVariable Long id){
        autoMarkaService.autoMarkaTorles(id);
        return ResponseEntity.noContent().build();
    }

    // UPDATE: meglévő autó márka módosítása ID alapján
    // DTO tartalmazza a módosított adatokat
    // Visszatér: 204 No Content, ha sikeres
    // Csak adminok érhetik el (@PreAuthorize)
    @PutMapping("/modositas/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> autoMarkaModositas(@PathVariable Long id, @Valid @RequestBody AutoMarkaModositasDto dto){
        autoMarkaService.autoMarkaModositas(id,dto);
        return ResponseEntity.noContent().build();
    }
}
