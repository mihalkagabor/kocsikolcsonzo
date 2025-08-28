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


    @Autowired
    public FelhasznaloAdatService(FelhasznaloAdatokRepository felhasználóiAdatokRepository, PasswordEncoder passwordEncoder) {
        this.felhasznaloAdatokRepository = felhasználóiAdatokRepository;
        this.passwordEncoder = passwordEncoder;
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
        FelhasznaloAdatai bejelentkezett = felhasznaloAzonositas();

        if(bejelentkezett.getFelhasznaloID().equals(id)){
            throw new IllegalStateException("Nem törölheted saját magad!");
        }
        if(!felhasznaloAdatokRepository.existsById(id)){
            throw new EntityNotFoundException("Nem található ilyen Id: " +id);
        }
        felhasznaloAdatokRepository.deleteById(id);
    }

    public FelhasznaloAdatai felhasznaloAzonositas(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        Object principal = authentication.getPrincipal();
        FelhasznaloAdatReszletek bejelentkezettFelhasznalo=null;

        if (principal instanceof FelhasznaloAdatReszletek) {
             bejelentkezettFelhasznalo = (FelhasznaloAdatReszletek) principal;
        } else {
            throw new IllegalStateException("A felhasználó nincs hitelesítve vagy a hitelesítési objektum érvénytelen.");
        }
        return bejelentkezettFelhasznalo.getUserEntity();
    }


    public void felhasznaloAdatModositas(Long id, FelhasznaloAdatModositasDto dto){
        FelhasznaloAdatai felhasznaloAdat = felhasznaloAdatokRepository.findById(id)
                .orElseThrow(()->new EntityNotFoundException("nincs ilyen id-jú felhasználó"));


            if (felhasznaloAzonositas().getFelhasznaloTipusa().equals(FelhasznaloTipusa.ADMIN)) {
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
