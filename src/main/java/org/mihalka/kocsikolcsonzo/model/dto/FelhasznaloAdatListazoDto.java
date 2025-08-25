package org.mihalka.kocsikolcsonzo.model.dto;

import lombok.Data;
import org.mihalka.kocsikolcsonzo.model.entity.FelhasznaloAdatai;
import org.mihalka.kocsikolcsonzo.model.enums.FelhasznaloTipusa;

@Data
public class FelhasznaloAdatListazoDto {

    private Long felhasznaloID;
    private String felhasznaloNev;
    private FelhasznaloTipusa felhasznaloTipusa;
    private String teljesNev;
    private Boolean aktívE;
    private String jelszo;

    public FelhasznaloAdatListazoDto(FelhasznaloAdatai entitas){
        this.felhasznaloID = entitas.getFelhasznaloID();
        this.felhasznaloNev=entitas.getFelhasznaloNev();
        this.felhasznaloTipusa=entitas.getFelhasznaloTipusa();
        this.teljesNev=entitas.getTeljesNév();
        this.aktívE=entitas.getAktivE();
        this.jelszo=entitas.getJelszo();
    }

}
