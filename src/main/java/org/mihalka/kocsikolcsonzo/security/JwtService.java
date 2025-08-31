package org.mihalka.kocsikolcsonzo.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.mihalka.kocsikolcsonzo.model.entity.FelhasznaloAdatai;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtService {

    @Value("${app.jwt.secret}")
    private String secretKey;

    @Value("${app.jwt.expirationMs}")
    private long expiration;

    // Titkos kulcs létrehozása a JWT aláíráshoz
    private Key getSigningKey() {
        return Keys.hmacShaKeyFor(secretKey.getBytes());
    }

    /**
     * Új JWT token generálása egy felhasználóhoz.
     * A token tartalmazza:
     *  - subject: felhasználónév
     *  - claim: role (felhasználó típusa)
     *  - issuedAt: mikor lett kiállítva
     *  - expiration: meddig érvényes
     */
    public String generateToken(FelhasznaloAdatai felhasznalo) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + expiration);

        // Felhasználó szerepkörének (role) kinyerése
        String role = felhasznalo.getFelhasznaloTipusa().name();

        return Jwts.builder()
                .setSubject(felhasznalo.getFelhasznaloNev())
                .claim("role", role)
                .setIssuedAt(now)
                .setExpiration(expiryDate)
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    // Felhasználónév kiolvasása a tokenből
    public String extractUsername(String token) {
        return getClaims(token).getSubject();
    }

    // Token aláírásának és szintaxisának ellenőrzése
    public boolean validateToken(String token) {
        try {
            Jwts.parserBuilder()
                    .setSigningKey(getSigningKey())
                    .build()
                    .parseClaimsJws(token);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            System.out.println("Érvénytelen JWT token: " + e.getMessage());
            return false;
        }
    }

    // Token érvényességének ellenőrzése adott felhasználóhoz
    public boolean isTokenValid(String token, UserDetails userDetails) {
        final String username = extractUsername(token);
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }

    // Megnézi, hogy lejárt-e a token
    private boolean isTokenExpired(String token) {
        return getClaims(token).getExpiration().before(new Date());
    }

    // Token belső adatai (claims) kiolvasása
    private Claims getClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}
