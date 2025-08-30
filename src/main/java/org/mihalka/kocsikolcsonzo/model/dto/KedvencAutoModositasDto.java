package org.mihalka.kocsikolcsonzo.model.dto;

import lombok.Data;

@Data // Lombok: automatikusan generál getter, setter, toString, equals, hashCode

public class KedvencAutoModositasDto {

    // Autó évjárata (pl. 2020)
    private Integer evjarat;

    // Autó színe
    private String szin;

    // Üzemanyag típusa (pl. BENZIN, DIESEL, ELEKTROMOS)
    private String uzemanyag;

    // Autó típusa (pl. Civic, Focus)
    private String autoTipusNev;

    // A felhasználó azonosítója, akihez a kedvenc autó tartozik
    private Long felhasznaloAdatai;
}
