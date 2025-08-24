package org.mihalka.kocsikolcsonzo.model.dto;

import lombok.Data;
import org.mihalka.kocsikolcsonzo.model.entity.KedvencAutoTabla;
import org.mihalka.kocsikolcsonzo.model.enums.Uzemanyag;

@Data
public class KedvencAutoListazasaDto {

    private Long azonosito;
    private Integer evjarat;
    private String szin;
    private Uzemanyag uzemanyag;
    private Long autoTipus;
    private Long felhasznaloAdatai;

    public KedvencAutoListazasaDto(KedvencAutoTabla entity){
        this.azonosito = entity.getAzonosito();
        this.evjarat= entity.getEvjarat();
        this.szin= entity.getSzin();
        this.uzemanyag= entity.getUzemanyag();
        this.autoTipus=entity.getAutoTipus().getAzonosito();
        this.felhasznaloAdatai=entity.getFelhasznaloAdatai().getFelhasznaloID();
    }
}
