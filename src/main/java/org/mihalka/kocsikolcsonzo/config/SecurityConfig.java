package org.mihalka.kocsikolcsonzo.config;

import org.mihalka.kocsikolcsonzo.repository.FelhasznaloAdatokRepository;
import org.mihalka.kocsikolcsonzo.security.JwtAuthFilter;
import org.mihalka.kocsikolcsonzo.security.JwtAuthenticationEntryPoint;
import org.mihalka.kocsikolcsonzo.util.CustomAuthenticationProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration // Ez jelzi, hogy ez egy konfigurációs osztály
@EnableWebSecurity // Engedélyezi a Spring Security konfigurációt
@EnableMethodSecurity // Engedélyezi a metódus szintű jogosultság ellenőrzést (@PreAuthorize, @Secured, stb.)
public class SecurityConfig {

    // Saját authentication provider bean
    // Ez végzi a felhasználók adatbázisból való betöltését és a jelszó ellenőrzést
    @Bean
    public CustomAuthenticationProvider customAuthenticationProvider(FelhasznaloAdatokRepository repo, PasswordEncoder passwordEncoder) {
        return new CustomAuthenticationProvider(repo, passwordEncoder);
    }

    // PasswordEncoder bean
    // BCrypt algoritmust használunk a jelszavak titkosításához és ellenőrzéséhez
    //EZ egy jóval modernebb titkosítás, mint az Sha256, amit nem is ajánlott használni, ebben a keretrendszerben.
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Security filter lánc beállítása
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http,
                                                   JwtAuthFilter jwtAuthFilter,
                                                   JwtAuthenticationEntryPoint authEntryPoint,
                                                   CustomAuthenticationProvider customAuthProvider) throws Exception {

        http
                .cors(Customizer.withDefaults()) // CORS engedélyezése
                .csrf(AbstractHttpConfigurer::disable) // CSRF védelem kikapcsolása (stateless API miatt)
                .exceptionHandling(exception -> exception
                        .authenticationEntryPoint(authEntryPoint) // Ha nincs vagy hibás a token -> 401 Unauthorized
                )
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)) // Session helyett JWT token alapú autentikáció
                .authenticationProvider(customAuthProvider) // Saját authentikációs provider beállítása
                .formLogin(AbstractHttpConfigurer::disable) // Form alapú login tiltása, mert JWT-t használunk
                .authorizeHttpRequests(auth -> auth
                        // Auth végpontok (login, token frissítés) mindenki számára elérhetőek
                        .requestMatchers("/api/auth/**").permitAll()
                        // Regisztráció (felhasználó létrehozás) szintén bárki számára elérhető
                        .requestMatchers("/api/felhasznalo_adat/keszites").permitAll()
                        // Minden más végpont eléréséhez érvényes JWT szükséges
                        .anyRequest().authenticated()
                )
                // JWT filter beszúrása a UsernamePasswordAuthenticationFilter elé
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    // AuthenticationManager bean
    // Ez felel a hitelesítési folyamat vezérléséért, a customAuthenticationProvider-rel együttműködve
    @Bean
    public AuthenticationManager authenticationManager(CustomAuthenticationProvider customAuthProvider) {
        return new ProviderManager(customAuthProvider);
    }
}
