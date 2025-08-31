package org.mihalka.kocsikolcsonzo.service;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.mihalka.kocsikolcsonzo.model.dto.KedvencAutoLetrehozasDto;
import org.mihalka.kocsikolcsonzo.model.dto.KedvencAutoListazasaDto;
import org.mihalka.kocsikolcsonzo.model.dto.KedvencAutoModositasDto;
import org.mihalka.kocsikolcsonzo.model.entity.AutoTipusSzotar;
import org.mihalka.kocsikolcsonzo.model.entity.FelhasznaloAdatai;
import org.mihalka.kocsikolcsonzo.model.entity.KedvencAutoTabla;
import org.mihalka.kocsikolcsonzo.model.enums.Uzemanyag;
import org.mihalka.kocsikolcsonzo.repository.KedvencAutoRepository;
import org.mihalka.kocsikolcsonzo.util.EntityFinder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

/**
 * Szolgáltatás a felhasználó kedvenc autóinak kezelésére
 */
@Service
@Transactional
public class KedvencAutoService {

    private final KedvencAutoRepository kedvencAutoRepository;
    private final EntityFinder finder;
    private final EntityFinder entityFinder;

    @Autowired
    public KedvencAutoService(KedvencAutoRepository kedvencAutoRepository, EntityFinder finder, EntityFinder entityFinder) {
        this.kedvencAutoRepository = kedvencAutoRepository;
        this.finder = finder;
        this.entityFinder = entityFinder;
    }

    /**
     * Kedvenc autó létrehozása a bejelentkezett felhasználóhoz
     */
    public KedvencAutoListazasaDto kedvencAutoLetrehozas(KedvencAutoLetrehozasDto dto){
        AutoTipusSzotar autoTipus = finder.getAutoTipus(dto.getAutoTipus());
        FelhasznaloAdatai felhasznaloAdatai = finder.getFelhasznalo();

        KedvencAutoTabla kedvencAuto = new KedvencAutoTabla(dto, autoTipus, felhasznaloAdatai);
        kedvencAutoRepository.save(kedvencAuto);

        return new KedvencAutoListazasaDto(kedvencAuto);
    }

    /**
     * Kedvenc autók listázása a bejelentkezett felhasználóhoz
     */
    public List<KedvencAutoListazasaDto> kedvencAutoListazas() {
        Long felhasznaloId = entityFinder.getFelhasznalo().getFelhasznaloID();

        return kedvencAutoRepository.findByFelhasznaloAdatai_FelhasznaloID(felhasznaloId).stream()
                .sorted(Comparator.comparing(KedvencAutoTabla::getEvjarat))
                .map(KedvencAutoListazasaDto::new)
                .toList();
    }

    /**
     * Kedvenc autó törlése ID alapján
     */
    public void kedvencAutoTorles(Long id){
        if(!kedvencAutoRepository.existsById(id)){
            throw new EntityNotFoundException("Nem található ilyen Id: " + id);
        }
        kedvencAutoRepository.deleteById(id);
    }

    /**
     * Kedvenc autó módosítása
     */
    public void kedvencAutoModositas(Long id, KedvencAutoModositasDto dto){
        KedvencAutoTabla kedvencAuto = kedvencAutoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Kedvenc autó nem található"));

        if (dto.getEvjarat() != null) kedvencAuto.setEvjarat(dto.getEvjarat());
        if (dto.getSzin() != null) kedvencAuto.setSzin(dto.getSzin());
        if (dto.getUzemanyag() != null)
            kedvencAuto.setUzemanyag(Uzemanyag.valueOf(dto.getUzemanyag().toUpperCase()));
        if (dto.getAutoTipusNev() != null)
            kedvencAuto.setAutoTipus(finder.getAutoTipusNevbol(dto.getAutoTipusNev()));
        if (dto.getFelhasznaloAdatai() != null)
            kedvencAuto.setFelhasznaloAdatai(finder.getFelhasznalo());

        kedvencAutoRepository.save(kedvencAuto);
    }
}
