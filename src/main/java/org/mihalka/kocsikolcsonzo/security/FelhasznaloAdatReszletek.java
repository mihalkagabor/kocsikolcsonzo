package org.mihalka.kocsikolcsonzo.security;

import org.mihalka.kocsikolcsonzo.model.entity.FelhasznaloAdatai;
import org.mihalka.kocsikolcsonzo.model.enums.FelhasznaloTipusa;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;

public class FelhasznaloAdatReszletek implements UserDetails {

    // A felhasználó adatai
    private final FelhasznaloAdatai felhasznalo;

    // Konstruktor
    public FelhasznaloAdatReszletek(FelhasznaloAdatai felhasznalo) {
        this.felhasznalo = felhasznalo;
    }

    // Visszaadja az eredeti entitást
    public FelhasznaloAdatai getUserEntity() {
        return felhasznalo;
    }

    // Felhasználó jelszava
    @Override
    public String getPassword() {
        return felhasznalo.getJelszo();
    }

    // Felhasználónév
    @Override
    public String getUsername() {
        return felhasznalo.getFelhasznaloNev();
    }

    // Fiók lejárat ellenőrzés (mindig true)
    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    // Fiók zárolás ellenőrzés (mindig true)
    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    // Hitelesítés lejárat ellenőrzés (mindig true)
    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    // Fiók aktív-e
    @Override
    public boolean isEnabled() {
        return Boolean.TRUE.equals(felhasznalo.getAktivE());
    }

    // Felhasználó szerepkörei (ROLE_ prefix)
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        if (felhasznalo.getFelhasznaloTipusa() != null) {
            FelhasznaloTipusa role = felhasznalo.getFelhasznaloTipusa();
            return Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + role.name()));
        }
        return Collections.emptyList();
    }
}
