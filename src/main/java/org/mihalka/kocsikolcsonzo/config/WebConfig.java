package org.mihalka.kocsikolcsonzo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * {@code WebConfig} osztály felelős a webes konfigurációért,
 * különösen a CORS (Cross-Origin Resource Sharing) beállításokért.
 * <p>
 * Ez lehetővé teszi, hogy a frontend (pl. Angular app) hozzáférjen
 * a backend API végpontokhoz más domainről (localhost:4200).
 */
@Configuration
public class WebConfig {

    /**
     * CORS konfiguráció beállítása.
     * <p>
     * Engedélyezi az összes végpontot (/api/**),
     * csak a megadott frontend origin-ről,
     * a leggyakoribb HTTP metódusokat, és támogatja a cookie-kat/credentials-t.
     *
     * @return WebMvcConfigurer a CORS szabályokkal
     */
    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**")                  // minden útvonalra
                        .allowedOrigins("http://localhost:4200") // a frontend URL-je
                        .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                        .allowCredentials(true);             // cookie-k engedélyezése
            }
        };
    }
}
