package org.mihalka.kocsikolcsonzo.model.dto;

import lombok.Data;
import org.mihalka.kocsikolcsonzo.model.entity.FelhasznaloAdatai;

@Data // Lombok: automatikus getter, setter, equals, hashCode, toString generálása
public class FelhasznaloProfilDto {

    // Felhasználó teljes neve
    private String teljesNev;

    // Jelzés, hogy a felhasználó törlésre igényt tart-e
    private Boolean torlesiIgeny;

    /**
     * Konstruktor az entitásból DTO létrehozásához
     *
     * @param entity FelhasznaloAdatai entitás
     */
    public FelhasznaloProfilDto(FelhasznaloAdatai entity){
        this.teljesNev = entity.getTeljesNev();
        this.torlesiIgeny = entity.getTorlesIgeny();
    }
}
