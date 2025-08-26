package org.mihalka.kocsikolcsonzo.config;

import org.mihalka.kocsikolcsonzo.repository.FelhasznaloAdatokRepository;
import org.mihalka.kocsikolcsonzo.security.FelhasznaloAdatBetoltoService;
import org.mihalka.kocsikolcsonzo.security.JwtAuthFilter;
import org.mihalka.kocsikolcsonzo.security.JwtAuthenticationEntryPoint;
import org.mihalka.kocsikolcsonzo.util.CustomAuthenticationProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
/**
 * {@code SecurityConfig} osztály felelős a Spring Security konfiguráció beállításáért.
 * <p>
 * Ez határozza meg, hogyan történjen a hitelesítés, jogosultságkezelés,
 * valamint milyen biztonsági filterlánc működjön a backendben.
 * </p>
 */
@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    public CustomAuthenticationProvider customAuthenticationProvider(FelhasznaloAdatokRepository repo, PasswordEncoder passwordEncoder) {
        return new CustomAuthenticationProvider(repo, passwordEncoder);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
//
//@Bean
//public SecurityFilterChain securityFilterChain(HttpSecurity http, JwtAuthFilter jwtAuthFilter, JwtAuthenticationEntryPoint authEntryPoint) throws Exception {
//    http
//            .cors(Customizer.withDefaults())
//            .csrf(AbstractHttpConfigurer::disable)
//            .exceptionHandling(exception -> exception
//                    .authenticationEntryPoint(authEntryPoint)   // <<< ITT
//            )
//            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
//            .authorizeHttpRequests(auth -> auth
//                    .requestMatchers("/api/auth/**").permitAll()
//                    .requestMatchers("/api/felhasznalo_adat/keszites").permitAll()
//                    .anyRequest().authenticated() // <-- Maradjon ez a szabály!
//            )
//            .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);
//
//    return http.build();
//}

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http, JwtAuthFilter jwtAuthFilter, JwtAuthenticationEntryPoint authEntryPoint, CustomAuthenticationProvider customAuthProvider) throws Exception {
        http
                .cors(Customizer.withDefaults())
                .csrf(AbstractHttpConfigurer::disable)
                .exceptionHandling(exception -> exception
                        .authenticationEntryPoint(authEntryPoint)
                )
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authenticationProvider(customAuthProvider) // Ezzel egyértelműen beállítjuk a providert
                .formLogin(AbstractHttpConfigurer::disable) // TILTSUK LE A FORM LOGIN-T!
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/auth/**").permitAll()
                        .requestMatchers("/api/felhasznalo_adat/keszites").permitAll()
                        .anyRequest().authenticated()
                )
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }


//    @Bean
//    public AuthenticationManager authenticationManager(HttpSecurity http, CustomAuthenticationProvider customAuthProvider) throws Exception {
//        return http.getSharedObject(AuthenticationManagerBuilder.class)
//                .authenticationProvider(customAuthProvider)
//                .build();
//    }

    @Bean
    public AuthenticationManager authenticationManager(CustomAuthenticationProvider customAuthProvider) {
        return new ProviderManager(customAuthProvider);
    }
}

