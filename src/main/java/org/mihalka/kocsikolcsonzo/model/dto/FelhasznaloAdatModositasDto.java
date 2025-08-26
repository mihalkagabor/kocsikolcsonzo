package org.mihalka.kocsikolcsonzo.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.mihalka.kocsikolcsonzo.model.enums.FelhasznaloTipusa;

@Data
public class FelhasznaloAdatModositasDto {
    private String felhasznaloNev;

    private FelhasznaloTipusa felhasznaloTipusa;

    private String teljesNév;

    private Boolean aktivE;
    private Integer sikertelenBejelentkezes;

}
