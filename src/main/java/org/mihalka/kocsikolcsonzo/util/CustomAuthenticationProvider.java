package org.mihalka.kocsikolcsonzo.util;


import org.mihalka.kocsikolcsonzo.model.entity.FelhasznaloAdatai;
import org.mihalka.kocsikolcsonzo.repository.FelhasznaloAdatokRepository;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;
@Component
public class CustomAuthenticationProvider implements AuthenticationProvider {

    private final FelhasznaloAdatokRepository felhasznaloRepository;
    private final PasswordEncoder passwordEncoder;

    // Ez a változó fogja tartani az utoljára autentikált felhasználót
    private FelhasznaloAdatai lastAuthenticatedUser;

    public CustomAuthenticationProvider(FelhasznaloAdatokRepository felhasznaloRepository,
                                        PasswordEncoder passwordEncoder) {
        this.felhasznaloRepository = felhasznaloRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public Authentication authenticate(Authentication authentication) {
        UsernamePasswordAuthenticationToken authToken = (UsernamePasswordAuthenticationToken) authentication;

        String rawUsername = authToken.getName();
        String rawPassword = authToken.getCredentials().toString();

        FelhasznaloAdatai user = felhasznaloRepository.findAll().stream()
                .filter(u -> passwordEncoder.matches(rawUsername, u.getFelhasznaloNev()))
                .findFirst()
                .orElseThrow(() -> new BadCredentialsException("Hibás felhasználónév"));

        if (!passwordEncoder.matches(rawPassword, user.getJelszo())) {
            throw new BadCredentialsException("Hibás jelszó");
        }

        lastAuthenticatedUser = user; // elmentjük

        return new UsernamePasswordAuthenticationToken(
                rawUsername,
                null,
                List.of(new SimpleGrantedAuthority(user.getFelhasznaloTipusa().name()))
        );
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return UsernamePasswordAuthenticationToken.class.isAssignableFrom(authentication);
    }

    // getter a legutóbbi autentikált felhasználóhoz
    public FelhasznaloAdatai getLastAuthenticatedUser() {
        return lastAuthenticatedUser;
    }
}