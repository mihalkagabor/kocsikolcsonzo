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
    private String autoTipus;
    private String autoGyarto;


    public KedvencAutoListazasaDto(KedvencAutoTabla entity){
        this.azonosito = entity.getAzonosito();
        this.evjarat= entity.getEvjarat();
        this.szin= entity.getSzin();
        this.uzemanyag= entity.getUzemanyag();
        this.autoTipus=entity.getAutoTipus().getMegnevezes();
        this.autoGyarto = entity.getAutoTipus().getAutoMarka().getMegnevezes();
    }
}
