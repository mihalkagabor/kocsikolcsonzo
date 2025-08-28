package org.mihalka.kocsikolcsonzo.service;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.mihalka.kocsikolcsonzo.model.dto.FelhasznaloAdatLetrehozasDTO;
import org.mihalka.kocsikolcsonzo.model.dto.FelhasznaloAdatListazoDto;
import org.mihalka.kocsikolcsonzo.model.dto.FelhasznaloAdatModositasDto;
import org.mihalka.kocsikolcsonzo.model.dto.FelhasznaloProfilDto;
import org.mihalka.kocsikolcsonzo.model.entity.FelhasznaloAdatai;
import org.mihalka.kocsikolcsonzo.model.enums.FelhasznaloTipusa;
import org.mihalka.kocsikolcsonzo.repository.FelhasznaloAdatokRepository;
import org.mihalka.kocsikolcsonzo.security.FelhasznaloAdatReszletek;
import org.mihalka.kocsikolcsonzo.util.EntityFinder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class FelhasznaloAdatService {

    private final FelhasznaloAdatokRepository felhasznaloAdatokRepository;
    private final PasswordEncoder passwordEncoder;
    private final EntityFinder entityFinder;


    @Autowired
    public FelhasznaloAdatService(FelhasznaloAdatokRepository felhasználóiAdatokRepository, PasswordEncoder passwordEncoder, EntityFinder entityFinder) {
        this.felhasznaloAdatokRepository = felhasználóiAdatokRepository;
        this.passwordEncoder = passwordEncoder;
        this.entityFinder = entityFinder;
    }

    public void felhasznaloAdatLetrehozas(FelhasznaloAdatLetrehozasDTO dto){
        FelhasznaloAdatai felhasznalo = new FelhasznaloAdatai(dto);
        felhasznalo.setFelhasznaloNev(passwordEncoder.encode(dto.getFelhasznaloNev()));
        felhasznalo.setJelszo(passwordEncoder.encode(dto.getJelszo()));
        felhasznaloAdatokRepository.save(felhasznalo);
    }

    public List<FelhasznaloAdatListazoDto> felhasznaloAdatListazo (){
        return felhasznaloAdatokRepository.findAll().stream()
                .sorted(Comparator.comparing(FelhasznaloAdatai::getTeljesNev))
                .map(FelhasznaloAdatListazoDto::new)
                .collect(Collectors.toList());
    }

    public void felhasznaloAdatTorles(Long id){
        FelhasznaloAdatai bejelentkezett = entityFinder.getFelhasznalo();

        if(bejelentkezett.getFelhasznaloID().equals(id)){
            throw new IllegalStateException("Nem törölheted saját magad!");
        }
        if(!felhasznaloAdatokRepository.existsById(id)){
            throw new EntityNotFoundException("Nem található ilyen Id: " +id);
        }
        felhasznaloAdatokRepository.deleteById(id);
    }


    public void felhasznaloAdatModositas(Long id, FelhasznaloAdatModositasDto dto){
        FelhasznaloAdatai felhasznaloAdat = felhasznaloAdatokRepository.findById(id)
                .orElseThrow(()->new EntityNotFoundException("nincs ilyen id-jú felhasználó"));


            if (entityFinder.getFelhasznalo().getFelhasznaloTipusa().equals(FelhasznaloTipusa.ADMIN)) {
                if (dto.getFelhasznaloNev() != null) felhasznaloAdat.setFelhasznaloNev(dto.getFelhasznaloNev());
                if (dto.getFelhasznaloTipusa() != null) felhasznaloAdat.setFelhasznaloTipusa(dto.getFelhasznaloTipusa());
                if (dto.getTeljesNev() != null) felhasznaloAdat.setTeljesNev(dto.getTeljesNev());
                if (dto.getAktivE() != null) felhasznaloAdat.setAktivE(dto.getAktivE());
                if (dto.getSikertelenBejelentkezes() != null) felhasznaloAdat.setSikertelenBejelentkezes(dto.getSikertelenBejelentkezes());
                if (dto.getTorlesIgeny() != null) felhasznaloAdat.setTorlesIgeny(dto.getTorlesIgeny());
            } else {
                if (dto.getTeljesNev() != null) felhasznaloAdat.setTeljesNev(dto.getTeljesNev());
                if (dto.getTorlesIgeny() != null) felhasznaloAdat.setTorlesIgeny(dto.getTorlesIgeny());
            }


        felhasznaloAdatokRepository.save(felhasznaloAdat);
    }


    public FelhasznaloProfilDto felhasznaloProfil(Long id){
        FelhasznaloAdatai felhasznaloAdat = felhasznaloAdatokRepository.findById(id)
                .orElseThrow(()->new EntityNotFoundException("nincs ilyen id-jú felhasználó"));

        FelhasznaloProfilDto felhasznaloProfilDto =new FelhasznaloProfilDto(felhasznaloAdat);
        return felhasznaloProfilDto;
    }




}
