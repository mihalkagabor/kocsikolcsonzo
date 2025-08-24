package org.mihalka.kocsikolcsonzo.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.mihalka.kocsikolcsonzo.model.enums.FelhasznaloTipusa;

@Data
public class FelhasznaloAdatLetrehozasDTO {

    @NotBlank(message = "Nem lehet üres a felhasználó név mező")
    private String felhasznaloNev;

    @NotNull(message = "Nem lehet üres a felhasználó típusa")
    private FelhasznaloTipusa felhasznaloTipusa;

    @NotBlank(message = "Nem lehet üres a jelszó mező")
    private String jelszo;

    @NotBlank(message = "Nem lehet üres a teljes név mező")
    private String teljesNév;

    @NotNull(message = "Nem lehet üres az aktív-e státusz jelző")
    private Boolean aktivE;

}
