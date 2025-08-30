package org.mihalka.kocsikolcsonzo.util;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.mihalka.kocsikolcsonzo.model.entity.*;
import org.mihalka.kocsikolcsonzo.repository.*;
import org.mihalka.kocsikolcsonzo.security.FelhasznaloAdatReszletek;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class EntityFinder {
    private final KedvencAutoRepository kedvencAutoRepository;
    private final AutoTipusRepository autoTipusRepository;
    private final FelhasznaloAdatokRepository felhasznaloAdatokRepository;
    private final AutoMarkaRepository autoMarkaRepository;
    private final AutoKepekRepository autoKepekRepository;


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

    public KedvencAutoTabla getKedvencAuto(Long id) {
        return kedvencAutoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Kedvenc autó nem található id=" + id));
    }

    public AutoTipusSzotar getAutoTipus(Long id) {
        return autoTipusRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Autótípus nem található id=" + id));
    }

    public AutoTipusSzotar getAutoTipusNevbol(String nev) {
        return autoTipusRepository.findByMegnevezes(nev)
                .orElseThrow(() -> new EntityNotFoundException("Autótípus nem található név alapján="+nev));
    }

    public FelhasznaloAdatai getFelhasznalo() {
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

    public AutoMarkaSzotar getAutoMarka(Long id) {
        return autoMarkaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Felhasználó nem található id=" + id));
    }
    public AutoKepekTabla getAutoKep(Long id) {
        return autoKepekRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Felhasználó nem található id=" + id));
    }

}
