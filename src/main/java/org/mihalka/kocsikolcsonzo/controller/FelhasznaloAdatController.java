package org.mihalka.kocsikolcsonzo.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.mihalka.kocsikolcsonzo.model.dto.*;
import org.mihalka.kocsikolcsonzo.service.FelhasznaloAdatService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// FelhasznaloAdatController: kezeli a felhasználói adatok CRUD műveleteit
// Adminok kezelhetik a felhasználók listázását, létrehozását, módosítását és törlését
@RestController
@RequestMapping("/api/felhasznalo_adat")
@AllArgsConstructor
public class FelhasznaloAdatController {

    // FelhasznaloAdatService: a felhasználók üzleti logikáját kezeli
    private final FelhasznaloAdatService felhasznaloAdatService;

    // CREATE: új felhasználó létrehozása
    // DTO tartalmazza a felhasználó adatait (név, felhasználónév, jelszó, stb.)
    // Visszatér: 201 Created, ha sikeres
    @PostMapping("/keszites")
    public ResponseEntity<Void> felhasznaloKeszitese(@Valid @RequestBody FelhasznaloAdatLetrehozasDTO dto){
        felhasznaloAdatService.felhasznaloAdatLetrehozas(dto);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    // READ: összes felhasználó listázása
    // Visszatér: lista DTO objektumokkal
    @GetMapping("/listazas")
    public ResponseEntity<List<FelhasznaloAdatListazoDto>> felhasznalokListazasa(){
        return ResponseEntity.ok(felhasznaloAdatService.felhasznaloAdatListazo());
    }

    // DELETE: felhasználó törlése ID alapján
    // Csak adminok érhetik el (@PreAuthorize)
    // Visszatér: 204 No Content, ha sikeres
    @DeleteMapping("/torles/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> felhasznaloAdatTorles(@PathVariable Long id){
        felhasznaloAdatService.felhasznaloAdatTorles(id);
        return ResponseEntity.noContent().build();
    }

    // UPDATE: felhasználó adatainak módosítása
    // DTO tartalmazza a módosított adatokat
    // Visszatér: 204 No Content, ha sikeres
    @PutMapping("/modositas")
    public ResponseEntity<Void> felhasznaloAdatModositas(@Valid @RequestBody FelhasznaloAdatModositasDto dto){
        felhasznaloAdatService.felhasznaloAdatModositas(dto);
        return ResponseEntity.noContent().build();
    }

    // READ: a saját felhasználói profil lekérése
    // Visszatér: FelhasznaloProfilDto objektummal
    @GetMapping("/profil")
    public ResponseEntity<FelhasznaloProfilDto> felhasznaloProfil(){
        return ResponseEntity.ok(felhasznaloAdatService.felhasznaloProfil());
    }
}
