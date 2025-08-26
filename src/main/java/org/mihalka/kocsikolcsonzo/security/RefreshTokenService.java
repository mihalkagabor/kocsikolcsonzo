package org.mihalka.kocsikolcsonzo.security;

import org.mihalka.kocsikolcsonzo.model.entity.FelhasznaloAdatai;
import org.mihalka.kocsikolcsonzo.model.entity.RefreshTokenEntity;
import org.mihalka.kocsikolcsonzo.repository.RefreshTokenRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

/**
 * Szolgáltatás osztály Refresh Token kezelésére.
 *
 * Feladata:
 * - Új refresh token létrehozása a felhasználónak
 * - Token érvényességének ellenőrzése
 * - Token kikeresése adatbázisból
 * - Felhasználóhoz tartozó refresh tokenek törlése
 */
@Service
public class RefreshTokenService {

    /**
     * Refresh token lejárati idő milliszekundumban.
     * (application.yml: app.jwt.refreshExpirationMs)
     */
    @Value("${app.jwt.refreshExpirationMs}")
    private Long refreshTokenDurationMs;

    private final RefreshTokenRepository refreshTokenRepository;

    public RefreshTokenService(RefreshTokenRepository refreshTokenRepository) {
        this.refreshTokenRepository = refreshTokenRepository;
    }

    /**
     * Új refresh token létrehozása a felhasználónak.
     *
     * @param user a felhasználó entitása
     * @return létrehozott RefreshTokenEntity
     */
    public RefreshTokenEntity createRefreshToken(FelhasznaloAdatai user) {
        RefreshTokenEntity refreshToken = new RefreshTokenEntity();

        refreshToken.setUser(user);
        refreshToken.setExpiryDate(Instant.now().plusMillis(refreshTokenDurationMs));
        refreshToken.setToken(UUID.randomUUID().toString());

        return refreshTokenRepository.save(refreshToken);
    }

    /**
     * Token érvényességének ellenőrzése.
     *
     * @param token RefreshTokenEntity
     * @return true, ha lejárt
     */
    public boolean isTokenExpired(RefreshTokenEntity token) {
        return token.getExpiryDate().isBefore(Instant.now());
    }

    /**
     * Refresh token törlése egy felhasználóhoz tartozóan.
     *
     * @param user a felhasználó
     */
    public void deleteByUser(FelhasznaloAdatai user) {
        refreshTokenRepository.deleteByUser(user);
    }

    /**
     * Refresh token kikeresése adatbázisból.
     *
     * @param token refresh token érték
     * @return megtalált RefreshTokenEntity
     * @throws RuntimeException ha nem található
     */
    public RefreshTokenEntity findByToken(String token) {
        return refreshTokenRepository.findByToken(token)
                .orElseThrow(() -> new RuntimeException("Refresh token not found: " + token));
    }
}
