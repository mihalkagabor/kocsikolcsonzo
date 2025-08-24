package org.mihalka.kocsikolcsonzo.model.dto;


import lombok.Data;
import org.mihalka.kocsikolcsonzo.model.entity.AutoKepekTabla;

import java.util.Base64;

@Data
public class AutoKepListazasDto {
    private Long azonosito;
    private Long kedvencAutoId;
    private String kepTartalom;

    public AutoKepListazasDto(AutoKepekTabla entity) {
        this.azonosito = entity.getAzonosito();
        this.kedvencAutoId = entity.getKedvencAuto().getAzonosito();
        this.kepTartalom = Base64.getEncoder().encodeToString(entity.getKepTartalom());
    }
}
