package org.mihalka.kocsikolcsonzo.model.dto;

import lombok.Data;

@Data
public class LoginRequest {
    private String felhasznaloNev;
    private String jelszo;
}
