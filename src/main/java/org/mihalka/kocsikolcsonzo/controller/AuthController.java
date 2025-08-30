package org.mihalka.kocsikolcsonzo.controller;

import lombok.RequiredArgsConstructor;
import org.mihalka.kocsikolcsonzo.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

// AuthController: kezeli a felhasználói autentikációt (bejelentkezés, token frissítés, kijelentkezés)
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    // AuthService: az autentikációs logika kezeléséért felelős service osztály
    private final AuthService authService;

    // Bejelentkezés felhasználónév és jelszó alapján
    // Sikeres bejelentkezés: accessToken és refreshToken visszaadása
    // Sikertelen bejelentkezés: 401-es státusz visszaadása
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String,String> loginRequest) {
        String felhasznaloNev = loginRequest.get("felhasznaloNev");
        String jelszo = loginRequest.get("jelszo");

        try {
            Map<String, String> tokens = authService.bejelentkezes(felhasznaloNev, jelszo);
            return ResponseEntity.ok(tokens);
        } catch (BadCredentialsException ex) {
            // Hibás felhasználónév/jelszó esetén 401-es státusz és hibaüzenet
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", ex.getMessage()));
        }
    }

    // Access token frissítése meglévő refresh token alapján
    // Visszaadja az új access tokent
    @PostMapping("/refresh-token")
    public ResponseEntity<Map<String,String>> refreshAccessToken(@RequestBody Map<String,String> tokenRequest) {
        String refreshToken = tokenRequest.get("refreshToken");
        String newAccessToken = authService.frissitAccessToken(refreshToken);
        return ResponseEntity.ok(Map.of("accessToken", newAccessToken));
    }

    // Kijelentkezés: a megadott refresh tokent törli az adatbázisból
    // Visszatér: 204 No Content, ha sikeres
    @PostMapping("/logout")
    public ResponseEntity<Void> logout(@RequestBody Map<String,String> logoutRequest) {
        String refreshToken = logoutRequest.get("refreshToken");
        authService.kijelentkezes(refreshToken);
        return ResponseEntity.noContent().build();
    }
}
