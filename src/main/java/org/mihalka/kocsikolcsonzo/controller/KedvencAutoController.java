package org.mihalka.kocsikolcsonzo.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.mihalka.kocsikolcsonzo.model.dto.KedvencAutoLetrehozasDto;
import org.mihalka.kocsikolcsonzo.model.dto.KedvencAutoListazasaDto;
import org.mihalka.kocsikolcsonzo.model.dto.KedvencAutoModositasDto;
import org.mihalka.kocsikolcsonzo.service.KedvencAutoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// KedvencAutoController: kezeli a felhasználók kedvenc autóinak CRUD műveleteit
@RestController
@RequestMapping("/api/kedvenc_auto")
@AllArgsConstructor
public class KedvencAutoController {

    // KedvencAutoService: a kedvenc autók üzleti logikáját kezeli
    private final KedvencAutoService kedvencAutoService;

    // CREATE: új kedvenc autó hozzáadása
    // DTO tartalmazza az autó típusát, évjáratot, színt, üzemanyagot stb.
    // Visszatér: 201 Created és a létrehozott kedvenc autó DTO
    @PostMapping("/keszites")
    public ResponseEntity<KedvencAutoListazasaDto> kedvencAutoLetrehozas(@Valid @RequestBody KedvencAutoLetrehozasDto dto){
        KedvencAutoListazasaDto dtjo = kedvencAutoService.kedvencAutoLetrehozas(dto);
        return new ResponseEntity<>(dtjo, HttpStatus.CREATED);
    }

    // READ: összes kedvenc autó lekérése
    // Visszatér: lista DTO objektumokkal
    @GetMapping("/listazas")
    public ResponseEntity<List<KedvencAutoListazasaDto>> kedvencAutoListazas(){
        return ResponseEntity.ok(kedvencAutoService.kedvencAutoListazas());
    }

    // DELETE: kedvenc autó törlése ID alapján
    // Visszatér: 204 No Content, ha sikeres
    @DeleteMapping("/torles/{id}")
    public ResponseEntity<Void> kedvencAutoTorles(@PathVariable Long id){
        kedvencAutoService.kedvencAutoTorles(id);
        return ResponseEntity.noContent().build();
    }

    // UPDATE: kedvenc autó adatainak módosítása ID alapján
    // DTO tartalmazza a módosított adatokat
    // Visszatér: 204 No Content, ha sikeres
    @PutMapping("/modositas/{id}")
    public ResponseEntity<Void> kedvencAutoModositas(@PathVariable Long id, @Valid @RequestBody KedvencAutoModositasDto dto){
        kedvencAutoService.kedvencAutoModositas(id, dto);
        return ResponseEntity.noContent().build();
    }
}
