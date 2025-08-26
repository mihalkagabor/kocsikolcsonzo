package org.mihalka.kocsikolcsonzo.model.dto;

import lombok.Data;
import org.mihalka.kocsikolcsonzo.model.entity.FelhasznaloAdatai;
import org.mihalka.kocsikolcsonzo.model.enums.FelhasznaloTipusa;

@Data
public class FelhasznaloAdatListazoDto {

    private Long felhasznaloID;
    private FelhasznaloTipusa felhasznaloTipusa;
    private String teljesNev;
    private Boolean aktivE;

    public FelhasznaloAdatListazoDto(FelhasznaloAdatai entitas){
        this.felhasznaloID = entitas.getFelhasznaloID();
        this.felhasznaloTipusa=entitas.getFelhasznaloTipusa();
        this.teljesNev=entitas.getTeljesNév();
        this.aktivE=entitas.getAktivE();
    }

}
