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

    public AutoTipusListazasDto autoTipusLetrehozas(AutoTipusLetrehozasDto dto){
        AutoMarkaSzotar autoMarkaEntity = finder.getAutoMarka(dto.getAutoMarka());

        Optional<AutoTipusSzotar> existingAutoTipus = autoTipusRepository.findByMegnevezesAndAutoMarka(dto.getMegnevezes(), autoMarkaEntity);
        System.out.println(existingAutoTipus);
        if (existingAutoTipus.isPresent()) {
            return new AutoTipusListazasDto(existingAutoTipus.get());
        }

        AutoTipusSzotar autoTipusEntity = new AutoTipusSzotar(dto, autoMarkaEntity);
        autoTipusRepository.save(autoTipusEntity);
        return new AutoTipusListazasDto(autoTipusEntity);
    }

    public List<AutoTipusListazasDto> autoTipusListazas(){
        return autoTipusRepository.findAll().stream()
                .sorted(Comparator.comparing(AutoTipusSzotar::getMegnevezes))
                .map(AutoTipusListazasDto::new)
                .toList();
    }

    public void autoTipusTorles(Long id){
        if(!autoTipusRepository.existsById(id)){
            throw new EntityNotFoundException("Nem található ilyen ID: " +id);
        }
        autoTipusRepository.deleteById(id);
    }


    public void autoTipusModositas(Long id, AutoTipusModositasDto dto){
        AutoTipusSzotar autoTipus = autoTipusRepository.findById(id)
                .orElseThrow(()-> new EntityNotFoundException("Nincs ilyen Id-jú autó típus" ));
        AutoMarkaSzotar autoMarka= finder.getAutoMarka(dto.getAutoMarka());
        if(dto.getMegnevezes() !=null) autoTipus.setMegnevezes(dto.getMegnevezes());
        if(dto.getAutoMarka() !=null) autoTipus.setAutoMarka(finder.getAutoMarka(dto.getAutoMarka()));
        autoTipusRepository.save(autoTipus);
    }

    // A keresési logikát itt bővítettem az üzleti szabályok szerint.
    public List<AutoTipusListazasDto> autoTipusKereses(String megnevezes, Long autoMarkaId) {
        if (autoMarkaId != null) {
            // Ha autoMarkaId van megadva, az alapján keresünk.
            // A repository metódust feltételezzük, ami az ID alapján keres.
            return autoTipusRepository.findByAutoMarkaAzonosito(autoMarkaId).stream()
                    .map(AutoTipusListazasDto::new)
                    .toList();
        } else if (megnevezes != null && megnevezes.length() >= 3) {
            // Ha megnevezés van megadva, és legalább 3 karakter, az alapján keresünk.
            return autoTipusRepository.findByMegnevezesContainingIgnoreCase(megnevezes).stream()
                    .map(AutoTipusListazasDto::new)
                    .toList();
        }

        // Alapértelmezett eset: egyik keresési feltétel sem teljesül.
        return List.of();
    }

}
