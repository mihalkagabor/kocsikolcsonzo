package org.mihalka.kocsikolcsonzo;

import org.mihalka.kocsikolcsonzo.security.JwtService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class KocsikolcsonzoApplication {

    public static void main(String[] args) {
        SpringApplication.run(KocsikolcsonzoApplication.class, args);
    }
//
//    @Bean
//    CommandLineRunner run(JwtService jwtService) {
//        return args -> {
//            String token = jwtService.generateToken("testuser");
//            System.out.println("Generated token: " + token);
//
//            String username = jwtService.extractUsername(token);
//            System.out.println("Username from token: " + username);
//        };
//    }

}
