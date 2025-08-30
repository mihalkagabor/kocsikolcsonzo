package org.mihalka.kocsikolcsonzo.model.dto;

import lombok.Data;

@Data // Lombok: automatikusan generál getter, setter, toString, equals, hashCode

public class KedvencAutoLetrehozasDto {

    // Autó évjárata
    private Integer evjarat;

    // Autó színe
    private String szin;

    // Üzemanyag típusa (pl. benzín, dízel, elektromos)
    private String uzemanyag;

    // Hivatkozás az autó típusára (AutoTipus entitás ID)
    private Long autoTipus;

    // Hivatkozás a felhasználóra (FelhasznaloAdatai entitás ID)
    private Long felhasznaloAdatai;
}
