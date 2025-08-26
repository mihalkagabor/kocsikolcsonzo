package org.mihalka.kocsikolcsonzo.controller;

import lombok.RequiredArgsConstructor;
import org.mihalka.kocsikolcsonzo.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * {@code AuthController} kezeli a felhasználói autentikációt:
 * bejelentkezés, token frissítés és kijelentkezés.
 */
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    /**
     * Bejelentkezés felhasználónév és jelszó alapján.
     * Visszaadja az access és refresh tokent.
     *
     * @param loginRequest Map<String, String> a felhasználónév/jelszó párossal
     *                     kulcsok: "felhasznaloNev", "jelszo"
     * @return ResponseEntity<Map<String,String>> accessToken és refreshToken
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String,String> loginRequest) {
        String felhasznaloNev = loginRequest.get("felhasznaloNev");
        String jelszo = loginRequest.get("jelszo");

        try {
            Map<String, String> tokens = authService.bejelentkezes(felhasznaloNev, jelszo);
            return ResponseEntity.ok(tokens);
        } catch (BadCredentialsException ex) {
            // Ha a Spring Security egy BadCredentialsException-t dob,
            // egy HTTP 401-es státuszkóddal és a kivétel üzenetével térünk vissza.
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", ex.getMessage()));
        }
    }

    /**
     * Frissíti az access tokent a meglévő refresh token alapján.
     *
     * @param tokenRequest Map<String,String> kulcs: "refreshToken"
     * @return ResponseEntity<String> új access token
     */
    @PostMapping("/refresh-token")
    public ResponseEntity<Map<String,String>> refreshAccessToken(@RequestBody Map<String,String> tokenRequest) {
        String refreshToken = tokenRequest.get("refreshToken");
        String newAccessToken = authService.frissitAccessToken(refreshToken);
        return ResponseEntity.ok(Map.of("accessToken", newAccessToken));
    }

    /**
     * Kijelentkezés: a megadott refresh tokent törli az adatbázisból.
     *
     * @param logoutRequest Map<String,String> kulcs: "refreshToken"
     * @return ResponseEntity<String> sikerüzenet
     */

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(@RequestBody Map<String,String> logoutRequest) {
        String refreshToken = logoutRequest.get("refreshToken");
        authService.kijelentkezes(refreshToken);
        return ResponseEntity.noContent().build();
    }
}