//package org.mihalka.kocsikolcsonzo.security;
//
//import io.jsonwebtoken.Claims;
//import io.jsonwebtoken.JwtException;
//import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.SignatureAlgorithm;
//import io.jsonwebtoken.security.Keys;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.stereotype.Component;
//
//import java.security.Key;
//import java.util.Date;
//
///**
// * Szolgáltatás osztály JWT tokenek kezelésére.
// *
// * Feladata:
// * - JWT generálása (access token)
// * - Felhasználónév kinyerése a tokenből
// * - Token érvényességének ellenőrzése
// * - Token lejárati státuszának vizsgálata
// */
//@Component
//public class JwtService {
//
//    /**
//     * A titkos kulcs a token aláíráshoz.
//     * Fontos: legalább 256 bit hosszú legyen.
//     * (A value az application.yml-ben van beállítva: app.jwt.secret)
//     */
//    @Value("${app.jwt.secret}")
//    private String secretKey;
//
//    /**
//     * Access token élettartama milliszekundumban.
//     * (application.yml: app.jwt.expirationMs)
//     */
//    @Value("${app.jwt.expirationMs}")
//    private long expiration;
//
//    /**
//     * Kulcs létrehozása a secretKey alapján.
//     *
//     * @return aláírási kulcs (HMAC-SHA)
//     */
//    private Key getSigningKey() {
//        return Keys.hmacShaKeyFor(secretKey.getBytes());
//    }
//
//    /**
//     * Új JWT access token létrehozása a felhasználónévhez.
//     *
//     * @param username a felhasználó neve
//     * @return generált JWT token
//     */
//    public String generateToken(String username) {
//        Date now = new Date();
//        Date expiryDate = new Date(now.getTime() + expiration);
//
//        return Jwts.builder()
//                .setSubject(username)       // token "tárgya" = felhasználónév
//                .setIssuedAt(now)           // mikor lett létrehozva
//                .setExpiration(expiryDate)  // lejárati idő
//                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
//                .compact();
//    }
//
//    /**
//     * Felhasználónév kinyerése a JWT tokenből.
//     *
//     * @param token a JWT
//     * @return a tokenben lévő felhasználónév
//     */
//    public String extractUsername(String token) {
//        return getClaims(token).getSubject();
//    }
//
//    /**
//     * Token érvényességének ellenőrzése (szintaxis + aláírás).
//     *
//     * @param token a JWT
//     * @return true, ha a token helyes és aláírás valid
//     */
//    public boolean validateToken(String token) {
//        try {
//            Jwts.parserBuilder()
//                    .setSigningKey(getSigningKey())
//                    .build()
//                    .parseClaimsJws(token);
//            return true;
//        } catch (JwtException | IllegalArgumentException e) {
//            System.out.println("Érvénytelen JWT token: " + e.getMessage());
//            return false;
//        }
//    }
//
//    /**
//     * Ellenőrzi, hogy a token:
//     * - ugyanahhoz a felhasználóhoz tartozik-e
//     * - még nem járt-e le
//     *
//     * @param token a JWT
//     * @param userDetails a felhasználó adatai
//     * @return true, ha a token érvényes
//     */
//    public boolean isTokenValid(String token, UserDetails userDetails) {
//        final String username = extractUsername(token);
//        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
//    }
//
//    /**
//     * Lejárt-e a token.
//     *
//     * @param token a JWT
//     * @return true, ha lejárt
//     */
//    private boolean isTokenExpired(String token) {
//        return getClaims(token).getExpiration().before(new Date());
//    }
//
//    /**
//     * Claims (token belső adatai) kinyerése.
//     *
//     * @param token a JWT
//     * @return claims objektum
//     */
//    private Claims getClaims(String token) {
//        return Jwts.parserBuilder()
//                .setSigningKey(getSigningKey())
//                .build()
//                .parseClaimsJws(token)
//                .getBody();
//    }
//}
//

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

    private Key getSigningKey() {
        return Keys.hmacShaKeyFor(secretKey.getBytes());
    }

    /**
     * Új JWT access token létrehozása a felhasználó adataihoz.
     * Hozzáadja a 'role' claim-et a tokenhez.
     *
     * @param felhasznalo a FelhasznaloAdatai entitás, amely tartalmazza a felhasználó adatait
     * @return generált JWT token
     */
    public String generateToken(FelhasznaloAdatai felhasznalo) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + expiration);

        // A szerepkör (role) kinyerése a FelhasznaloAdatai objektumból
        String role = felhasznalo.getFelhasznaloTipusa().name();

        return Jwts.builder()
                .setSubject(felhasznalo.getFelhasznaloNev())
                .claim("role", role)
                .claim("id", felhasznalo.getFelhasznaloID())
                .setIssuedAt(now)
                .setExpiration(expiryDate)
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    /**
     * Felhasználónév kinyerése a JWT tokenből.
     *
     * @param token a JWT
     * @return a tokenben lévő felhasználónév
     */
    public String extractUsername(String token) {
        return getClaims(token).getSubject();
    }

    /**
     * Token érvényességének ellenőrzése (szintaxis + aláírás).
     *
     * @param token a JWT
     * @return true, ha a token helyes és aláírás valid
     */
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

    /**
     * Ellenőrzi, hogy a token:
     * - ugyanahhoz a felhasználóhoz tartozik-e
     * - még nem járt-e le
     *
     * @param token a JWT
     * @param userDetails a felhasználó adatai
     * @return true, ha a token érvényes
     */
    public boolean isTokenValid(String token, UserDetails userDetails) {
        final String username = extractUsername(token);
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }

    /**
     * Lejárt-e a token.
     *
     * @param token a JWT
     * @return true, ha lejárt
     */
    private boolean isTokenExpired(String token) {
        return getClaims(token).getExpiration().before(new Date());
    }

    /**
     * Claims (token belső adatai) kinyerése.
     *
     * @param token a JWT
     * @return claims objektum
     */
    private Claims getClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}