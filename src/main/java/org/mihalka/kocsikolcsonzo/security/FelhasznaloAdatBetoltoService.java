package org.mihalka.kocsikolcsonzo.security;

import lombok.RequiredArgsConstructor;
import org.mihalka.kocsikolcsonzo.model.entity.FelhasznaloAdatai;
import org.mihalka.kocsikolcsonzo.repository.FelhasznaloAdatokRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 * {@code FelhasznaloAdatBetoltoService} felelős a felhasználók betöltéséért hitelesítéskor.
 * <p>
 * A Spring Security a {@link UserDetailsService} interfészt használja arra,
 * hogy bejelentkezéskor egy felhasználó adatait (felhasználónév/email, jelszó, jogosultságok) betöltse.
 * <p>
 * Ez az implementáció a {@link FelhasznaloAdatokRepository}-t használja arra,
 * hogy megkeresse a felhasználót email vagy felhasználónév alapján.
 */
@Service
@RequiredArgsConstructor
public class FelhasznaloAdatBetoltoService  implements UserDetailsService {

    private final FelhasznaloAdatokRepository felhasznaloRepository;

    /**
     * Betölti a felhasználót a megadott azonosító (felhasználónév vagy email) alapján.
     * @param username a felhasználó azonosítója (lehet email vagy felhasználónév)
     * @return {@link UserDetails} objektum, amely tartalmazza a felhasználó hitelesítési adatait
     * @throws UsernameNotFoundException ha nem található felhasználó az adott azonosítóval
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        FelhasznaloAdatai felhasznalo = felhasznaloRepository.findByFelhasznaloNev(username)
                .orElseThrow(()-> {
                    return new UsernameNotFoundException("User not found with identifier: " + username);
                });
        return new FelhasznaloAdatReszletek(felhasznalo);
    };
}
