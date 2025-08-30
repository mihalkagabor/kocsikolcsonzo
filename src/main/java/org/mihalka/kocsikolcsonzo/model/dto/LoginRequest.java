package org.mihalka.kocsikolcsonzo.model.dto;

import lombok.Data;

@Data // Lombok: automatikusan generál getter, setter, toString, equals, hashCode

public class LoginRequest {

    // Bejelentkezéshez szükséges felhasználónév
    private String felhasznaloNev;

    // Bejelentkezéshez szükséges jelszó
    private String jelszo;
}
