package org.mihalka.kocsikolcsonzo.service;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.mihalka.kocsikolcsonzo.model.dto.AutoTipusLetrehozasDto;
import org.mihalka.kocsikolcsonzo.model.dto.AutoTipusListazasDto;
import org.mihalka.kocsikolcsonzo.model.dto.AutoTipusModositasDto;
import org.mihalka.kocsikolcsonzo.model.entity.AutoMarkaSzotar;
import org.mihalka.kocsikolcsonzo.model.entity.AutoTipusSzotar;
import org.mihalka.kocsikolcsonzo.repository.AutoTipusRepository;
import org.mihalka.kocsikolcsonzo.util.EntityFinder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/**
 * Szolgáltatás osztály az autótípusok kezelésére.
 */
@Service
@Transactional
public class AutoTipusService {
    private final AutoTipusRepository autoTipusRepository;
    private final EntityFinder finder;

    @Autowired
    public AutoTipusService(AutoTipusRepository autoTipusRepository, EntityFinder finder) {
        this.autoTipusRepository = autoTipusRepository;
        this.finder = finder;
    }

    /**
     * Új autótípus létrehozása.
     * Ha már létezik ugyanazzal a névvel és márkával, a meglévőt adja vissza.
     */
    public AutoTipusListazasDto autoTipusLetrehozas(AutoTipusLetrehozasDto dto) {
        AutoMarkaSzotar autoMarkaEntity = finder.getAutoMarka(dto.getAutoMarka());

        // Ellenőrizzük, hogy létezik-e már ilyen típus ugyanahhoz a márkához
        Optional<AutoTipusSzotar> existingAutoTipus =
                autoTipusRepository.findByMegnevezesAndAutoMarka(dto.getMegnevezes(), autoMarkaEntity);

        if (existingAutoTipus.isPresent()) {
            return new AutoTipusListazasDto(existingAutoTipus.get());
        }

        AutoTipusSzotar autoTipusEntity = new AutoTipusSzotar(dto, autoMarkaEntity);
        autoTipusRepository.save(autoTipusEntity);
        return new AutoTipusListazasDto(autoTipusEntity);
    }

    /**
     * Autótípusok listázása név szerint rendezve.
     */
    public List<AutoTipusListazasDto> autoTipusListazas() {
        return autoTipusRepository.findAll().stream()
                .sorted(Comparator.comparing(AutoTipusSzotar::getMegnevezes))
                .map(AutoTipusListazasDto::new)
                .toList();
    }

    /**
     * Autótípus törlése ID alapján.
     */
    public void autoTipusTorles(Long id) {
        if (!autoTipusRepository.existsById(id)) {
            throw new EntityNotFoundException("Nem található ilyen ID: " + id);
        }
        autoTipusRepository.deleteById(id);
    }

    /**
     * Autótípus módosítása ID alapján.
     */
    public void autoTipusModositas(Long id, AutoTipusModositasDto dto) {
        AutoTipusSzotar autoTipus = autoTipusRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Nincs ilyen ID-jú autó típus"));

        if (dto.getMegnevezes() != null) autoTipus.setMegnevezes(dto.getMegnevezes());
        if (dto.getAutoMarka() != null) {
            AutoMarkaSzotar autoMarka = finder.getAutoMarka(dto.getAutoMarka());
            autoTipus.setAutoMarka(autoMarka);
        }

        autoTipusRepository.save(autoTipus);
    }

    /**
     * Autótípus keresése név vagy márka alapján.
     * - Ha van márka ID → azon belül listázza a típusokat
     * - Ha van név (legalább 3 karakter) → név alapján keres
     * - Ha egyik sincs → üres lista
     */
    public List<AutoTipusListazasDto> autoTipusKereses(String megnevezes, Long autoMarkaId) {
        if (autoMarkaId != null) {
            return autoTipusRepository.findByAutoMarkaAzonosito(autoMarkaId).stream()
                    .map(AutoTipusListazasDto::new)
                    .toList();
        } else if (megnevezes != null && megnevezes.length() >= 3) {
            return autoTipusRepository.findByMegnevezesContainingIgnoreCase(megnevezes).stream()
                    .map(AutoTipusListazasDto::new)
                    .toList();
        }

        return List.of();
    }
}
