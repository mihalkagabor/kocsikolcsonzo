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
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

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
            Long felhasznalokSzama = felhasznaloAdatokRepository.count();


        FelhasznaloAdatai felhasznalo = new FelhasznaloAdatai(dto);
        if(felhasznalokSzama==0){
            felhasznalo.setFelhasznaloTipusa(FelhasznaloTipusa.ADMIN);
        }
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

//    public void felhasznaloAdatTorles(Long id){
//        FelhasznaloAdatai bejelentkezett = entityFinder.getFelhasznalo();
//
//        if(bejelentkezett.getFelhasznaloID().equals(id)){
//            throw new IllegalStateException("Nem törölheted saját magad!");
//        }
//        if(!felhasznaloAdatokRepository.existsById(id)){
//            throw new EntityNotFoundException("Nem található ilyen Id: " +id);
//        }
//        felhasznaloAdatokRepository.deleteById(id);
//    }



    public void felhasznaloAdatTorles(Long id) {
        FelhasznaloAdatai bejelentkezett = entityFinder.getFelhasznalo();

        // Saját magát nem törölheti
        if (bejelentkezett.getFelhasznaloID().equals(id)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Nem törölheted saját magad!"
            );
        }

        // Ha nem létezik a felhasználó
        if (!felhasznaloAdatokRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Nem található ilyen Id: " + id
            );
        }

        // Törlés
        felhasznaloAdatokRepository.deleteById(id);
    }



    public void felhasznaloAdatModositas(FelhasznaloAdatModositasDto dto) {
        FelhasznaloAdatai currentUser = entityFinder.getFelhasznalo();
        FelhasznaloAdatai targetUser = currentUser; // alapértelmezett: saját user

        // ADMIN: ha küldtek dto-ban ID-t, módosítsd azt a felhasználót
        if (currentUser.getFelhasznaloTipusa() == FelhasznaloTipusa.ADMIN && dto.getFelhasznaloID() != null) {
            targetUser = felhasznaloAdatokRepository.findById(dto.getFelhasznaloID())
                    .orElseThrow(() -> new EntityNotFoundException("Nincs ilyen felhasználó"));
        }

        // ADMIN: minden mező módosítható
        if (currentUser.getFelhasznaloTipusa() == FelhasznaloTipusa.ADMIN) {
            if (dto.getFelhasznaloNev() != null) targetUser.setFelhasznaloNev(dto.getFelhasznaloNev());
            if (dto.getFelhasznaloTipusa() != null) targetUser.setFelhasznaloTipusa(dto.getFelhasznaloTipusa());
            if (dto.getTeljesNev() != null) targetUser.setTeljesNev(dto.getTeljesNev());
            if (dto.getAktivE() != null) targetUser.setAktivE(dto.getAktivE());
            if (dto.getSikertelenBejelentkezes() != null) targetUser.setSikertelenBejelentkezes(dto.getSikertelenBejelentkezes());
            if (dto.getTorlesIgeny() != null) targetUser.setTorlesIgeny(dto.getTorlesIgeny());
        }
        // NEM ADMIN: csak saját teljesNev és torlesIgeny módosítható
        else {
            if (dto.getTeljesNev() != null) targetUser.setTeljesNev(dto.getTeljesNev());
            if (dto.getTorlesIgeny() != null) targetUser.setTorlesIgeny(dto.getTorlesIgeny());
        }

        felhasznaloAdatokRepository.save(targetUser);
    }

    public FelhasznaloProfilDto felhasznaloProfil(){
      FelhasznaloAdatai felhasznaloAdat = entityFinder.getFelhasznalo();

        FelhasznaloProfilDto felhasznaloProfilDto =new FelhasznaloProfilDto(felhasznaloAdat);
        return felhasznaloProfilDto;
    }




}
