package org.mihalka.kocsikolcsonzo.controller;

import jakarta.persistence.Entity;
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

@RestController
@RequestMapping("/api/kedvenc_auto")
@AllArgsConstructor
public class KedvencAutoController {

private final KedvencAutoService kedvencAutoService;

@PostMapping("/keszites")
public ResponseEntity<KedvencAutoListazasaDto> kedvencAutoLetrehozas(@Valid @RequestBody KedvencAutoLetrehozasDto dto){
    KedvencAutoListazasaDto dtjo= kedvencAutoService.kedvencAutoLetrehozas(dto);
    return new ResponseEntity<>(dtjo,HttpStatus.CREATED);
}

@GetMapping("/listazas/{id}")
    public ResponseEntity<List<KedvencAutoListazasaDto>> kedvencAutoListazas(@PathVariable Long id){
    return ResponseEntity.ok(kedvencAutoService.kedvencAutoListazas(id));
    }

    @DeleteMapping("/torles/{id}")
    public ResponseEntity<Void> kedvencAutoTorles(@PathVariable Long id){
        kedvencAutoService.kedvencAutoTorles(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/modositas/{id}")
    public ResponseEntity<Void> kedvencAutoModositas(@PathVariable Long id, @Valid @RequestBody KedvencAutoModositasDto dto){
    kedvencAutoService.kedvencAutoModositas(id,dto);
    return ResponseEntity.noContent().build();
    }


}
