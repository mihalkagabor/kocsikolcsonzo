package org.mihalka.kocsikolcsonzo.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.mihalka.kocsikolcsonzo.model.dto.AutoTipusLetrehozasDto;
import org.mihalka.kocsikolcsonzo.model.dto.AutoTipusListazasDto;
import org.mihalka.kocsikolcsonzo.model.dto.AutoTipusModositasDto;
import org.mihalka.kocsikolcsonzo.service.AutoTipusService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auto_tipus")
@AllArgsConstructor
public class AutoTipusController {
    private final AutoTipusService autoTipusService;

    @PostMapping("/keszites")
    public ResponseEntity<AutoTipusListazasDto> autoTipusLetrehozas(@Valid @RequestBody AutoTipusLetrehozasDto dto){
        AutoTipusListazasDto responseDto = autoTipusService.autoTipusLetrehozas(dto);
        return new ResponseEntity<>(responseDto, HttpStatus.CREATED);

    }

    @GetMapping("/listazas")
    public ResponseEntity<List<AutoTipusListazasDto>> autoTipusListazas(){
        return ResponseEntity.ok(autoTipusService.autoTipusListazas());
    }


    @DeleteMapping("/torles/{id}")
    public ResponseEntity<Void> autoTipusTorles(@PathVariable Long id){
        autoTipusService.autoTipusTorles(id);
        return ResponseEntity.noContent().build();
    }
    @PutMapping("/modositas/{id}")
    public ResponseEntity<Void> autoTipusModositas(@PathVariable Long id, @Valid @RequestBody AutoTipusModositasDto dto){
        autoTipusService.autoTipusModositas(id,dto);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/kereses")
    public ResponseEntity<List<AutoTipusListazasDto>> autoTipusKereses(
            @RequestParam(required = false) String megnevezes,
            @RequestParam(required = false) Long autoMarkaId) {

        List<AutoTipusListazasDto> eredmenyek = autoTipusService.autoTipusKereses(megnevezes, autoMarkaId);
        return ResponseEntity.ok(eredmenyek);
    }


}
