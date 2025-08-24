package org.mihalka.kocsikolcsonzo.service;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.mihalka.kocsikolcsonzo.model.dto.AutoMarkaLetrhozasDto;
import org.mihalka.kocsikolcsonzo.model.dto.KedvencAutoLetrehozasDto;
import org.mihalka.kocsikolcsonzo.model.dto.KedvencAutoListazasaDto;
import org.mihalka.kocsikolcsonzo.model.dto.KedvencAutoModositasDto;
import org.mihalka.kocsikolcsonzo.model.entity.AutoTipusSzotar;
import org.mihalka.kocsikolcsonzo.model.entity.FelhasznaloAdatai;
import org.mihalka.kocsikolcsonzo.model.entity.KedvencAutoTabla;
import org.mihalka.kocsikolcsonzo.model.enums.Uzemanyag;
import org.mihalka.kocsikolcsonzo.repository.AutoTipusRepository;
import org.mihalka.kocsikolcsonzo.repository.FelhasznaloAdatokRepository;
import org.mihalka.kocsikolcsonzo.repository.KedvencAutoRepository;
import org.mihalka.kocsikolcsonzo.util.EntityFinder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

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

    public void kedvencAutoLetrehozas(KedvencAutoLetrehozasDto dto){
        AutoTipusSzotar autoTipus =finder.getAutoTipus(dto.getAutoTipus());
        FelhasznaloAdatai felhasznaloAdatai=finder.getFelhasznalo(dto.getFelhasznaloAdatai());

        KedvencAutoTabla kedvencAuto=new KedvencAutoTabla(dto,autoTipus,felhasznaloAdatai);
        kedvencAutoRepository.save(kedvencAuto);
    }

    public List<KedvencAutoListazasaDto> kedvencAutoListazas (){
        return kedvencAutoRepository.findAll().stream()
                .sorted(Comparator.comparing(KedvencAutoTabla::getEvjarat))
                .map(KedvencAutoListazasaDto::new)
                .toList();
    }

    public void kedvencAutoTorles(Long id){
        if(!kedvencAutoRepository.existsById(id)){
            throw new EntityNotFoundException("Nem található ilyen Id: " +id);
        }
        kedvencAutoRepository.deleteById(id);
    }

    public void kedvencAutoModositas(Long id, KedvencAutoModositasDto dto){
        KedvencAutoTabla kedvencAuto =kedvencAutoRepository.findById(id)
                .orElseThrow(()-> new EntityNotFoundException("Kedvenc autó nem található"));

        if (dto.getEvjarat() != null) kedvencAuto.setEvjarat(dto.getEvjarat());
        if (dto.getSzin() != null) kedvencAuto.setSzin(dto.getSzin());
        if (dto.getUzemanyag() != null) kedvencAuto.setUzemanyag(Uzemanyag.valueOf(dto.getUzemanyag().toUpperCase()));
        if (dto.getAutoTipus() != null) kedvencAuto.setAutoTipus(finder.getAutoTipus(dto.getAutoTipus()));
        if (dto.getFelhasznaloAdatai() != null) kedvencAuto.setFelhasznaloAdatai(finder.getFelhasznalo(dto.getFelhasznaloAdatai()));
        kedvencAutoRepository.save(kedvencAuto);
    }
}
