package org.mihalka.kocsikolcsonzo.model.dto;

import lombok.Data;
import org.mihalka.kocsikolcsonzo.model.entity.FelhasznaloAdatai;

@Data

public class FelhasznaloProfilDto {

    private String teljesNev;
    private Boolean torlesiIgeny;

    public FelhasznaloProfilDto(FelhasznaloAdatai entity){
        this.teljesNev=entity.getTeljesNev();
        this.torlesiIgeny=entity.getTorlesIgeny();
    }
}

