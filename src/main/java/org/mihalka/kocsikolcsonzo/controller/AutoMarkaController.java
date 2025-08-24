package org.mihalka.kocsikolcsonzo.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.mihalka.kocsikolcsonzo.model.dto.AutoMarkaLetrhozasDto;
import org.mihalka.kocsikolcsonzo.model.dto.AutoMarkaListazasDto;
import org.mihalka.kocsikolcsonzo.model.dto.AutoMarkaModositasDto;
import org.mihalka.kocsikolcsonzo.model.dto.KedvencAutoModositasDto;
import org.mihalka.kocsikolcsonzo.service.AutoMarkaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auto_marka")
@AllArgsConstructor
public class AutoMarkaController {
    private final AutoMarkaService autoMarkaService;

    @PostMapping("/keszites")
    public ResponseEntity<Void> autoMarkaLetrehozas(@Valid @RequestBody AutoMarkaLetrhozasDto dto){
        autoMarkaService.autoMarkaLetrehozas(dto);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @GetMapping("/listazas")
    public ResponseEntity<List<AutoMarkaListazasDto>> autoMarkaListazas(){
        return ResponseEntity.ok(autoMarkaService.autoMarkaListazas());
    }

    @DeleteMapping("/torles/{id}")
    public ResponseEntity<Void> autoMarkaTorles(@PathVariable Long id){
        autoMarkaService.autoMarkaTorles(id);
        return ResponseEntity.noContent().build();
    }
    @PutMapping("/modositas/{id}")
    public ResponseEntity<Void> autoMarkaModositas(@PathVariable Long id, @Valid @RequestBody AutoMarkaModositasDto dto){
        autoMarkaService.autoMarkaModositas(id,dto);
        return ResponseEntity.noContent().build();
    }


}
