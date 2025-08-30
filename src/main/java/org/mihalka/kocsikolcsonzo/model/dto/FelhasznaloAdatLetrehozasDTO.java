package org.mihalka.kocsikolcsonzo.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.mihalka.kocsikolcsonzo.model.enums.FelhasznaloTipusa;

@Data // Lombok: automatikus getter, setter, equals, hashCode, toString generálása
public class FelhasznaloAdatLetrehozasDTO {

    // Felhasználónév (nem lehet üres)
    @NotBlank(message = "Nem lehet üres a felhasználó név mező")
    private String felhasznaloNev;

    // Felhasználó típusa (ADMIN vagy USER, nem lehet null)
    @NotNull(message = "Nem lehet üres a felhasználó típusa")
    private FelhasznaloTipusa felhasznaloTipusa;

    // Jelszó (nem lehet üres)
    @NotBlank(message = "Nem lehet üres a jelszó mező")
    private String jelszo;

    // Teljes név (nem lehet üres)
    @NotBlank(message = "Nem lehet üres a teljes név mező")
    private String teljesNev;

    // Aktív státusz (true/false, nem lehet null)
    @NotNull(message = "Nem lehet üres az aktív-e státusz jelző")
    private Boolean aktivE;

}
