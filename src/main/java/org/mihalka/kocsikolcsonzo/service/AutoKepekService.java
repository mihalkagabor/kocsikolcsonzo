package org.mihalka.kocsikolcsonzo.service;

import jakarta.transaction.Transactional;
import org.mihalka.kocsikolcsonzo.model.dto.AutoKepLetrehozasDto;
import org.mihalka.kocsikolcsonzo.model.dto.AutoKepListazasDto;
import org.mihalka.kocsikolcsonzo.model.dto.AutoKepModositasDto;
import org.mihalka.kocsikolcsonzo.model.entity.AutoKepekTabla;
import org.mihalka.kocsikolcsonzo.model.entity.KedvencAutoTabla;
import org.mihalka.kocsikolcsonzo.repository.AutoKepekRepository;
import org.mihalka.kocsikolcsonzo.util.EntityFinder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Szolgáltatás osztály az autóképek kezelésére.
 */
@Transactional
@Service
public class AutoKepekService {

    private final AutoKepekRepository autoKepekRepository;
    private final EntityFinder finder;

    @Autowired
    public AutoKepekService(AutoKepekRepository autoKepekRepository, EntityFinder finder) {
        this.autoKepekRepository = autoKepekRepository;
        this.finder = finder;
    }

    /**
     * Új autókép létrehozása.
     */
    public void autoKepLetrehozas(AutoKepLetrehozasDto dto) {
        KedvencAutoTabla kedvencAuto = finder.getKedvencAuto(dto.getKedvencAutoId());

        AutoKepekTabla autoKep = new AutoKepekTabla();
        autoKep.setKepTartalom(dto.getKepTartalom());
        autoKep.setKedvencAuto(kedvencAuto);

        autoKepekRepository.save(autoKep);
    }

    /**
     * Autóképek listázása, azonosító szerint rendezve.
     */
    public List<AutoKepListazasDto> autoKepListazas() {
        return autoKepekRepository.findAll().stream()
                .sorted(Comparator.comparing(AutoKepekTabla::getAzonosito))
                .map(AutoKepListazasDto::new)
                .collect(Collectors.toList());
    }

    /**
     * Autókép módosítása.
     */
    public void autoKepModositas(Long id, AutoKepModositasDto dto) {
        AutoKepekTabla kep = finder.getAutoKep(id);

        if (dto.getKepTartalom() != null) {
            kep.setKepTartalom(dto.getKepTartalom());
        }
        if (dto.getKedvencAutoId() != null) {
            KedvencAutoTabla kedvencAuto = finder.getKedvencAuto(dto.getKedvencAutoId());
            kep.setKedvencAuto(kedvencAuto);
        }

        autoKepekRepository.save(kep);
    }

    /**
     * Autókép törlése.
     */
    public void autoKepTorles(Long id) {
        AutoKepekTabla kep = finder.getAutoKep(id);
        autoKepekRepository.delete(kep);
    }
}
