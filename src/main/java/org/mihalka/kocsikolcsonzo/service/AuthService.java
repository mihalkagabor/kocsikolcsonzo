//package org.mihalka.kocsikolcsonzo.service;
//
//import org.mihalka.kocsikolcsonzo.model.entity.FelhasznaloAdatai;
//import org.mihalka.kocsikolcsonzo.model.entity.RefreshTokenEntity;
//import org.mihalka.kocsikolcsonzo.repository.FelhasznaloAdatokRepository;
//import org.mihalka.kocsikolcsonzo.repository.RefreshTokenRepository;
//import org.mihalka.kocsikolcsonzo.security.JwtService;
//import org.mihalka.kocsikolcsonzo.security.RefreshTokenService;
//import org.mihalka.kocsikolcsonzo.util.CustomAuthenticationProvider;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.Authentication;
//import org.springframework.stereotype.Service;
//
//import java.util.Map;
//import java.util.Optional;
//
///**
// * {@code AuthService} kezeli a felhasználók bejelentkezését, kijelentkezését,
// * valamint a JWT és refresh tokenek generálását és érvényesítését.
// */
//@Service
//public class AuthService {
//
//    private final AuthenticationManager authenticationManager;
//    private final JwtService jwtService;
//    private final RefreshTokenService refreshTokenService;
//    private final FelhasznaloAdatokRepository felhasznaloRepository;
//    private final RefreshTokenRepository refreshTokenRepository;
//    private final CustomAuthenticationProvider customAuthProvider; // ← ide
//
//
//    public AuthService(AuthenticationManager authenticationManager,
//                       JwtService jwtService,
//                       RefreshTokenService refreshTokenService,
//                       FelhasznaloAdatokRepository felhasznaloRepository,
//                       RefreshTokenRepository refreshTokenRepository, CustomAuthenticationProvider customAuthProvider) {
//        this.authenticationManager = authenticationManager;
//        this.jwtService = jwtService;
//        this.refreshTokenService = refreshTokenService;
//        this.felhasznaloRepository = felhasznaloRepository;
//        this.refreshTokenRepository = refreshTokenRepository;
//        this.customAuthProvider = customAuthProvider;
//    }
//
//    /**
//     * Bejelentkezteti a felhasználót a megadott azonosító (felhasználónév ) és jelszó alapján.
//     * @param felhasznaloNev felhasználónév vagy email
//     * @param jelszo a felhasználó jelszava
//     * @return Map, amely tartalmazza az access token-t és a refresh token-t
//     */
//    public Map<String, String> bejelentkezes(String felhasznaloNev, String jelszo) {
//        System.out.println(">> AUTH SERVICE CALLED, user=" + felhasznaloNev);
//
//        Authentication auth = new UsernamePasswordAuthenticationToken(felhasznaloNev, jelszo);
//        System.out.println("Auth token created: " + auth);
//
//        Authentication authenticated = authenticationManager.authenticate(auth);
//        System.out.println("Authenticated token: " + authenticated);
//
//        String username = authenticated.getName();
//        System.out.println("Authenticated username: " + username);
//
//        // JWT access token generálása
//        String accessToken = jwtService.generateToken(username);
//
//        // Felhasználó lekérése a CustomAuthenticationProviderből
//        FelhasznaloAdatai user = ((CustomAuthenticationProvider) customAuthProvider)
//                .getLastAuthenticatedUser();
//
//        // Refresh token létrehozása
//        String refreshToken = refreshTokenService.createRefreshToken(user).getToken();
//
//        return Map.of(
//                "accessToken", accessToken,
//                "refreshToken", refreshToken
//        );
//    }
//
//    /**
//     * Új access token generálása meglévő refresh token alapján.
//     * @param refreshToken a felhasználó refresh token-je
//     * @return új JWT access token
//     */
//    public String frissitAccessToken(String refreshToken) {
//        RefreshTokenEntity refreshTokenEntity = refreshTokenService.findByToken(refreshToken);
//
//        if (refreshTokenService.isTokenExpired(refreshTokenEntity)) {
//            throw new RuntimeException("A refresh token lejárt, jelentkezzen be újra.");
//        }
//
//        String username = refreshTokenEntity.getUser().getFelhasznaloNev() ;
//
//        return jwtService.generateToken(username);
//    }
//
//    /**
//     * Kijelentkezteti a felhasználót a refresh token törlésével.
//     * @param refreshToken a törlendő refresh token
//     */
//    public void kijelentkezes(String refreshToken) {
//        Optional<RefreshTokenEntity> tokenOpt = refreshTokenRepository.findByToken(refreshToken);
//        tokenOpt.ifPresentOrElse(
//                refreshTokenRepository::delete,
//                () -> { throw new IllegalArgumentException("Refresh token nem található"); }
//        );
//    }
//}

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
                       RefreshTokenRepository refreshTokenRepository, CustomAuthenticationProvider customAuthProvider) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.refreshTokenService = refreshTokenService;
        this.felhasznaloRepository = felhasznaloRepository;
        this.refreshTokenRepository = refreshTokenRepository;
        this.customAuthProvider = customAuthProvider;
    }

    /**
     * Bejelentkezteti a felhasználót a megadott azonosító (felhasználónév ) és jelszó alapján.
     * @param felhasznaloNev felhasználónév vagy email
     * @param jelszo a felhasználó jelszava
     * @return Map, amely tartalmazza az access token-t és a refresh token-t
     */
    public Map<String, String> bejelentkezes(String felhasznaloNev, String jelszo) {
         int szamlalo =0;
        System.out.println("szervíz bejelentkezés hívása" +(szamlalo+1));

        Authentication auth = new UsernamePasswordAuthenticationToken(felhasznaloNev, jelszo);

        Authentication authenticated = authenticationManager.authenticate(auth);

        // Felhasználó lekérése a CustomAuthenticationProviderből
        FelhasznaloAdatai user = ((CustomAuthenticationProvider) customAuthProvider).getLastAuthenticatedUser();

        // JWT access token generálása, a user objektum átadásával
        String accessToken = jwtService.generateToken(user);

        // Refresh token létrehozása
        String refreshToken = refreshTokenService.createRefreshToken(user).getToken();

        return Map.of(
                "accessToken", accessToken,
                "refreshToken", refreshToken
        );
    }

    /**
     * Új access token generálása meglévő refresh token alapján.
     * @param refreshToken a felhasználó refresh token-je
     * @return új JWT access token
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
     * Kijelentkezteti a felhasználót a refresh token törlésével.
     * @param refreshToken a törlendő refresh token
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