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
import org.mihalka.kocsikolcsonzo.util.EntityFinder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Szolgáltatás osztály a felhasználói adatok kezelésére.
 */
@Service
@Transactional
public class FelhasznaloAdatService {

    private final FelhasznaloAdatokRepository felhasznaloAdatokRepository;
    private final PasswordEncoder passwordEncoder;
    private final EntityFinder entityFinder;

    @Autowired
    public FelhasznaloAdatService(FelhasznaloAdatokRepository felhasznaloAdatokRepository,
                                  PasswordEncoder passwordEncoder,
                                  EntityFinder entityFinder) {
        this.felhasznaloAdatokRepository = felhasznaloAdatokRepository;
        this.passwordEncoder = passwordEncoder;
        this.entityFinder = entityFinder;
    }

    /**
     * Új felhasználó létrehozása.
     * - Ha az első felhasználó → ADMIN lesz
     * - Ha a felhasználónév már foglalt → hibát dob
     */
    public void felhasznaloAdatLetrehozas(FelhasznaloAdatLetrehozasDTO dto) {
        if (letezikMarIlyenFelhasznalo(dto.getFelhasznaloNev())) {
            throw new IllegalArgumentException("Ez a felhasználónév már foglalt!");
        }

        Long felhasznalokSzama = felhasznaloAdatokRepository.count();
        FelhasznaloAdatai felhasznalo = new FelhasznaloAdatai(dto);

        // Az első felhasználó automatikusan admin
        if (felhasznalokSzama == 0) {
            felhasznalo.setFelhasznaloTipusa(FelhasznaloTipusa.ADMIN);
        }

        // Jelszó és felhasználónév titkosítása
        felhasznalo.setFelhasznaloNev(passwordEncoder.encode(dto.getFelhasznaloNev()));
        felhasznalo.setJelszo(passwordEncoder.encode(dto.getJelszo()));

        felhasznaloAdatokRepository.save(felhasznalo);
    }

    /**
     * Ellenőrzi, hogy létezik-e már ilyen felhasználónév.
     */
    public boolean letezikMarIlyenFelhasznalo(String beirtFelhasznaloNev) {
        return felhasznaloAdatokRepository.findAll().stream()
                .anyMatch(user -> passwordEncoder.matches(beirtFelhasznaloNev, user.getFelhasznaloNev()));
    }

    /**
     * Felhasználók listázása név szerint rendezve.
     */
    public List<FelhasznaloAdatListazoDto> felhasznaloAdatListazo() {
        return felhasznaloAdatokRepository.findAll().stream()
                .sorted(Comparator.comparing(FelhasznaloAdatai::getTeljesNev))
                .map(FelhasznaloAdatListazoDto::new)
                .collect(Collectors.toList());
    }

    /**
     * Felhasználó törlése ID alapján.
     * - Saját magát nem törölheti senki
     */
    public void felhasznaloAdatTorles(Long id) {
        FelhasznaloAdatai bejelentkezett = entityFinder.getFelhasznalo();

        if (bejelentkezett.getFelhasznaloID().equals(id)) {
            throw new IllegalStateException("Nem törölheted saját magad!");
        }
        if (!felhasznaloAdatokRepository.existsById(id)) {
            throw new EntityNotFoundException("Nem található ilyen Id: " + id);
        }
        felhasznaloAdatokRepository.deleteById(id);
    }

    /**
     * Felhasználó módosítása.
     * - ADMIN: bármelyik felhasználót tudja módosítani
     * - NEM ADMIN: csak a saját adatait tudja változtatni (név, törlés igény, jelszó)
     */
    public void felhasznaloAdatModositas(FelhasznaloAdatModositasDto dto) {
        FelhasznaloAdatai currentUser = entityFinder.getFelhasznalo();
        FelhasznaloAdatai targetUser = currentUser; // alap: saját fiók

        // ADMIN: ha van megadott ID, akkor azt a felhasználót módosítja
        if (currentUser.getFelhasznaloTipusa() == FelhasznaloTipusa.ADMIN && dto.getFelhasznaloID() != null) {
            targetUser = felhasznaloAdatokRepository.findById(dto.getFelhasznaloID())
                    .orElseThrow(() -> new EntityNotFoundException("Nincs ilyen felhasználó"));
        }

        // ADMIN minden mezőt tud módosítani
        if (currentUser.getFelhasznaloTipusa() == FelhasznaloTipusa.ADMIN) {
            if (dto.getFelhasznaloNev() != null) targetUser.setFelhasznaloNev(dto.getFelhasznaloNev());
            if (dto.getFelhasznaloTipusa() != null) targetUser.setFelhasznaloTipusa(dto.getFelhasznaloTipusa());
            if (dto.getTeljesNev() != null) targetUser.setTeljesNev(dto.getTeljesNev());
            if (dto.getAktivE() != null) targetUser.setAktivE(dto.getAktivE());
            if (dto.getSikertelenBejelentkezes() != null) targetUser.setSikertelenBejelentkezes(dto.getSikertelenBejelentkezes());
            if (dto.getTorlesIgeny() != null) targetUser.setTorlesIgeny(dto.getTorlesIgeny());
            if (dto.getJelszo() != null) targetUser.setJelszo(passwordEncoder.encode(dto.getJelszo()));
        }
        // NEM ADMIN: csak név, törlés igény és jelszó módosítható
        else {
            if (dto.getTeljesNev() != null) targetUser.setTeljesNev(dto.getTeljesNev());
            if (dto.getTorlesIgeny() != null) targetUser.setTorlesIgeny(dto.getTorlesIgeny());
            if (dto.getJelszo() != null) targetUser.setJelszo(passwordEncoder.encode(dto.getJelszo()));
        }

        felhasznaloAdatokRepository.save(targetUser);
    }

    /**
     * Bejelentkezett felhasználó profil adatainak lekérdezése.
     */
    public FelhasznaloProfilDto felhasznaloProfil() {
        FelhasznaloAdatai felhasznaloAdat = entityFinder.getFelhasznalo();
        return new FelhasznaloProfilDto(felhasznaloAdat);
    }
}
