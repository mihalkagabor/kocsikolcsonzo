package org.mihalka.kocsikolcsonzo.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.mihalka.kocsikolcsonzo.model.dto.*;
import org.mihalka.kocsikolcsonzo.model.entity.FelhasznaloAdatai;
import org.mihalka.kocsikolcsonzo.security.FelhasznaloAdatBetoltoService;
import org.mihalka.kocsikolcsonzo.security.FelhasznaloAdatReszletek;
import org.mihalka.kocsikolcsonzo.service.FelhasznaloAdatService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/felhasznalo_adat")
@AllArgsConstructor
public class FelhasznaloAdatController {
    private final FelhasznaloAdatService felhasznaloAdatService;


    @PostMapping("/keszites")
    public ResponseEntity<Void> felhasznaloKeszitese(@Valid @RequestBody FelhasznaloAdatLetrehozasDTO dto){
        System.out.println(dto);
        felhasznaloAdatService.felhasznaloAdatLetrehozas(dto);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @GetMapping("/listazas")
    public ResponseEntity<List<FelhasznaloAdatListazoDto>> felhasznalokListazasa(){
return ResponseEntity.ok( felhasznaloAdatService.felhasznaloAdatListazo());
    }

    @DeleteMapping("/torles/{id}")
    public ResponseEntity<Void> felhasznaloAdatTorles(@PathVariable Long id){
        felhasznaloAdatService.felhasznaloAdatTorles(id);
        return ResponseEntity.noContent().build();
    }




    @PutMapping("/modositas/{id}")
    @PreAuthorize("hasRole('ADMIN')") // <-- Ezt kell hozzáadni
    public ResponseEntity<Void> felhasznaloAdatModositas(@PathVariable Long id, @Valid @RequestBody FelhasznaloAdatModositasDto dto){
        System.out.println(dto);
        felhasznaloAdatService.felhasznaloAdatModositas(id,dto);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/modositas/sajat")
    public ResponseEntity<Void> modositasSajatProfil(
            @Valid @RequestBody FelhasznaloAdatModositasDto dto,
            @AuthenticationPrincipal FelhasznaloAdatReszletek userDetails) {

        // a teljes entitást kérjük ki, majd abból az ID-t
        Long userId = userDetails.getUserEntity().getFelhasznaloID();

        felhasznaloAdatService.felhasznaloAdatModositas(userId, dto);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/profil/{id}")
    public ResponseEntity<FelhasznaloProfilDto> felhasznaloProfil(@PathVariable Long id){
        System.out.println("A bekapott id:" + id);
        return ResponseEntity.ok( felhasznaloAdatService.felhasznaloProfil(id));

    }

}
