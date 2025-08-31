package org.mihalka.kocsikolcsonzo.service;

import org.mihalka.kocsikolcsonzo.model.entity.FelhasznaloAdatai;
import org.mihalka.kocsikolcsonzo.model.entity.RefreshTokenEntity;
import org.mihalka.kocsikolcsonzo.repository.FelhasznaloAdatokRepository;
import org.mihalka.kocsikolcsonzo.repository.RefreshTokenRepository;
import org.mihalka.kocsikolcsonzo.security.JwtService;
import org.mihalka.kocsikolcsonzo.security.RefreshTokenService;
import org.mihalka.kocsikolcsonzo.util.CustomAuthenticationProvider;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;
import java.util.Optional;

/**
 * Felhasználói autentikáció kezelése (login, logout, token frissítés).
 */
@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final RefreshTokenService refreshTokenService;
    private final FelhasznaloAdatokRepository felhasznaloRepository;
    private final RefreshTokenRepository refreshTokenRepository;
    private final CustomAuthenticationProvider customAuthProvider;

    public AuthService(AuthenticationManager authenticationManager,
                       JwtService jwtService,
                       RefreshTokenService refreshTokenService,
                       FelhasznaloAdatokRepository felhasznaloRepository,
                       RefreshTokenRepository refreshTokenRepository,
                       CustomAuthenticationProvider customAuthProvider) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.refreshTokenService = refreshTokenService;
        this.felhasznaloRepository = felhasznaloRepository;
        this.refreshTokenRepository = refreshTokenRepository;
        this.customAuthProvider = customAuthProvider;
    }

    /**
     * Bejelentkezés felhasználónév és jelszó alapján.
     * Visszaadja az access és refresh tokeneket.
     */
    public Map<String, String> bejelentkezes(String felhasznaloNev, String jelszo) {
        Authentication auth = new UsernamePasswordAuthenticationToken(felhasznaloNev, jelszo);
        Authentication authenticated = authenticationManager.authenticate(auth);

        // Felhasználó lekérése az utolsó autentikációból
        FelhasznaloAdatai user = (FelhasznaloAdatai) authenticated.getPrincipal();
        // Access és refresh token generálása
        String accessToken = jwtService.generateToken(user);
        String refreshToken = refreshTokenService.createRefreshToken(user).getToken();

        return Map.of(
                "accessToken", accessToken,
                "refreshToken", refreshToken
        );
    }

    /**
     * Új access token készítése egy érvényes refresh token alapján.
     */
    public String frissitAccessToken(String refreshToken) {
        RefreshTokenEntity refreshTokenEntity = refreshTokenService.findByToken(refreshToken);

        if (refreshTokenService.isTokenExpired(refreshTokenEntity)) {
            throw new RuntimeException("A refresh token lejárt, jelentkezzen be újra.");
        }

        FelhasznaloAdatai user = refreshTokenEntity.getUser();
        return jwtService.generateToken(user);
    }

    /**
     * Kijelentkezés: a refresh token törlésével.
     */
    @Transactional
    public void kijelentkezes(String refreshToken) {
        Optional<RefreshTokenEntity> tokenOpt = refreshTokenRepository.findByToken(refreshToken);
        tokenOpt.ifPresentOrElse(
                refreshTokenRepository::delete,
                () -> { throw new IllegalArgumentException("Refresh token nem található"); }
        );
    }
}
