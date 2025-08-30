package org.mihalka.kocsikolcsonzo.model.dto;

import lombok.Data;
import org.mihalka.kocsikolcsonzo.model.entity.AutoMarkaSzotar;
import org.mihalka.kocsikolcsonzo.model.entity.AutoTipusSzotar;

@Data
public class AutoTipusListazasDto {

    private Long azonosito;
    private String megnevezes;
    private Long autoMarka;
    private String automarkaMegnevezes;


    public AutoTipusListazasDto(AutoTipusSzotar entity){
        this.azonosito=entity.getAzonosito();
        this.megnevezes= entity.getMegnevezes();
        this.autoMarka=entity.getAutoMarka().getAzonosito();
        this.automarkaMegnevezes = entity.getAutoMarka().getMegnevezes();
    }
}
