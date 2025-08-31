package org.mihalka.kocsikolcsonzo.security;

import lombok.RequiredArgsConstructor;
import org.mihalka.kocsikolcsonzo.model.entity.FelhasznaloAdatai;
import org.mihalka.kocsikolcsonzo.repository.FelhasznaloAdatokRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
//felhasználó betöltésért és kesőbbi azonosításáért felelős service.
public class FelhasznaloAdatBetoltoService implements UserDetailsService {

    // Felhasználók tárolása az adatbázisban
    private final FelhasznaloAdatokRepository felhasznaloRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Megkeresi a felhasználót a név alapján
        FelhasznaloAdatai felhasznalo = felhasznaloRepository.findByFelhasznaloNev(username)
                .orElseThrow(() -> new UsernameNotFoundException(
                        "User not found with identifier: " + username
                ));

        // Visszaadja a felhasználó adatait a Spring Security-nek
        return new FelhasznaloAdatReszletek(felhasznalo);
    }
}
