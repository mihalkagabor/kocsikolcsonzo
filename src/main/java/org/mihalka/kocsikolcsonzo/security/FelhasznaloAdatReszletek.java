package org.mihalka.kocsikolcsonzo.security;

import org.mihalka.kocsikolcsonzo.model.entity.FelhasznaloAdatai;
import org.mihalka.kocsikolcsonzo.model.enums.FelhasznaloTipusa;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Collections;


/**
 * {@code FelhasznaloAdatReszletek} osztály a {@link FelhasznaloAdatai} entitást
 * alakítja át a Spring Security által használt {@link UserDetails} objektummá.
 * <p>
 * Ezen keresztül a Security modul képes ellenőrizni a felhasználó jelszavát,
 * felhasználónevét/email címét, valamint jogosultságait (szerepköreit).
 * <p>
 * Ez az osztály egy "adapter", amely a saját entitásainkat illeszti
 * a Spring Security által elvárt formátumhoz.
 */
public class FelhasznaloAdatReszletek implements UserDetails {
    private final FelhasznaloAdatai felhasznalo;

    /**
     * Konstruktor, amely beállítja a betöltött felhasználót.
     * @param felhasznalo a {@link FelhasznaloAdatai} entitás, amelyet a Security használni fog
     */
public FelhasznaloAdatReszletek(FelhasznaloAdatai felhasznalo) {
        this.felhasznalo = felhasznalo;
    }

    /**
     * Visszaadja az aktuális entitást (pl. ha a controllerben kell a felhasználóhoz hozzáférni).
     * @return a {@link FelhasznaloAdatai} objektum
     */
    public FelhasznaloAdatai getUserEntity(){
        return felhasznalo;
    }

    /**
     * Visszaadja a felhasználó jelszó-hash-ét (Spring Security ezt használja az ellenőrzéshez).
     */
    @Override
    public String getPassword() {
        return felhasznalo.getJelszo();
    }
    /**
     * Visszaadja a felhasználó azonosítóját (felhasználónév vagy email).
     */
    @Override
    public String getUsername() {
        return felhasznalo.getFelhasznaloNev();
    }

    @Override
    public boolean isAccountNonExpired() { return true; }

    @Override
    public boolean isAccountNonLocked() { return true; }

    @Override
    public boolean isCredentialsNonExpired() { return true; }

    @Override
    public boolean isEnabled() { return Boolean.TRUE.equals(felhasznalo.getAktivE()); }


    /**
     * Visszaadja a felhasználó szerepkörét (ROLE_ prefixszel, ahogy a Spring Security elvárja).
     */
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        if (felhasznalo.getFelhasznaloTipusa() != null) {
            FelhasznaloTipusa role = felhasznalo.getFelhasznaloTipusa();
            return Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + role.name()));
        }
        return Collections.emptyList(); // Ha nincs szerepkör, nincs jogosultság
    }

}

