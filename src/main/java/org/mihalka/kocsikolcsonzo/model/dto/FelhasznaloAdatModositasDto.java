package org.mihalka.kocsikolcsonzo.model.dto;

import lombok.Data;
import org.mihalka.kocsikolcsonzo.model.enums.FelhasznaloTipusa;

@Data // Lombok: automatikus getter, setter, equals, hashCode, toString generálása
public class FelhasznaloAdatModositasDto {

    // Felhasználó azonosító (UPDATE műveleteknél kötelező)
    private Long felhasznaloID;

    // Felhasználónév
    private String felhasznaloNev;

    // Felhasználó típusa (ADMIN vagy USER)
    private FelhasznaloTipusa felhasznaloTipusa;

    // Teljes név
    private String teljesNev;

    // Aktív státusz
    private Boolean aktivE;

    // Sikertelen bejelentkezések száma
    private Integer sikertelenBejelentkezes;

    // Jelzés, hogy törlésre van-e igény
    private Boolean torlesIgeny;

    //Jelszó
    private String jelszo;
}
