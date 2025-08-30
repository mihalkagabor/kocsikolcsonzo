package org.mihalka.kocsikolcsonzo.model.dto;

import lombok.Data;
import org.mihalka.kocsikolcsonzo.model.entity.FelhasznaloAdatai;
import org.mihalka.kocsikolcsonzo.model.enums.FelhasznaloTipusa;

@Data // Lombok: automatikus getter, setter, equals, hashCode, toString generálása
public class FelhasznaloAdatListazoDto {

    // Felhasználó azonosító
    private Long felhasznaloID;

    // Felhasználó típusa (ADMIN vagy USER)
    private FelhasznaloTipusa felhasznaloTipusa;

    // Teljes név
    private String teljesNev;

    // Aktív státusz
    private Boolean aktivE;

    // Jelzés, hogy a felhasználó törlésre került-e vagy igény van rá
    private Boolean torlesIgeny;

    /**
     * Konstruktor az entitás DTO-ba konvertálásához.
     *
     * @param entitas FelhasznaloAdatai entitás objektum
     */
    public FelhasznaloAdatListazoDto(FelhasznaloAdatai entitas){
        this.felhasznaloID = entitas.getFelhasznaloID();
        this.felhasznaloTipusa = entitas.getFelhasznaloTipusa();
        this.teljesNev = entitas.getTeljesNev();
        this.aktivE = entitas.getAktivE();
        this.torlesIgeny = entitas.getTorlesIgeny();
    }

}
