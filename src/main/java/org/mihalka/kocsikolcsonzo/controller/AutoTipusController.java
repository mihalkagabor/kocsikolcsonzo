package org.mihalka.kocsikolcsonzo.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.mihalka.kocsikolcsonzo.model.dto.AutoTipusLetrehozasDto;
import org.mihalka.kocsikolcsonzo.model.dto.AutoTipusListazasDto;
import org.mihalka.kocsikolcsonzo.model.dto.AutoTipusModositasDto;
import org.mihalka.kocsikolcsonzo.service.AutoTipusService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// AutoTipusController: kezeli az autó típusok CRUD műveleteit és keresést
@RestController
@RequestMapping("/api/auto_tipus")
@AllArgsConstructor
public class AutoTipusController {

    // AutoTipusService: az autó típusok üzleti logikáját kezeli
    private final AutoTipusService autoTipusService;

    // CREATE: új autó típus létrehozása
    // DTO tartalmazza a típus nevét és kapcsolódó márkát
    // Visszatér: létrehozott DTO + 201 Created, ha sikeres
    @PostMapping("/keszites")
    public ResponseEntity<AutoTipusListazasDto> autoTipusLetrehozas(@Valid @RequestBody AutoTipusLetrehozasDto dto){
        AutoTipusListazasDto responseDto = autoTipusService.autoTipusLetrehozas(dto);
        return new ResponseEntity<>(responseDto, HttpStatus.CREATED);
    }

    // READ: az összes autó típus lekérése
    // Visszatér: lista DTO objektumokkal
    @GetMapping("/listazas")
    public ResponseEntity<List<AutoTipusListazasDto>> autoTipusListazas(){
        return ResponseEntity.ok(autoTipusService.autoTipusListazas());
    }

    // DELETE: autó típus törlése ID alapján
    // Visszatér: 204 No Content, ha sikeres
    // Csak adminok érhetik el (@PreAuthorize)
    @DeleteMapping("/torles/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> autoTipusTorles(@PathVariable Long id){
        autoTipusService.autoTipusTorles(id);
        return ResponseEntity.noContent().build();
    }

    // UPDATE: meglévő autó típus módosítása ID alapján
    // DTO tartalmazza a módosított adatokat
    // Visszatér: 204 No Content, ha sikeres
    // Csak adminok érhetik el (@PreAuthorize)
    @PutMapping("/modositas/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> autoTipusModositas(@PathVariable Long id, @Valid @RequestBody AutoTipusModositasDto dto){
        autoTipusService.autoTipusModositas(id,dto);
        return ResponseEntity.noContent().build();
    }

    // SEARCH: autó típus keresése név és/vagy márka ID alapján
    // @RequestParam-ek opcionálisak, szűrési feltételnek felelnek meg
    // Visszatér: lista DTO objektumokkal, amelyek megfelelnek a keresésnek
    @GetMapping("/kereses")
    public ResponseEntity<List<AutoTipusListazasDto>> autoTipusKereses(
            @RequestParam(required = false) String megnevezes,
            @RequestParam(required = false) Long autoMarkaId) {

        List<AutoTipusListazasDto> eredmenyek = autoTipusService.autoTipusKereses(megnevezes, autoMarkaId);
        return ResponseEntity.ok(eredmenyek);
    }
}
