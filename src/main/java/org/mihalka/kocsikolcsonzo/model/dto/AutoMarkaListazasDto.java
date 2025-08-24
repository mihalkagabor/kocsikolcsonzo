package org.mihalka.kocsikolcsonzo.model.dto;

import lombok.Data;
import org.mihalka.kocsikolcsonzo.model.entity.AutoMarkaSzotar;

@Data
public class AutoMarkaListazasDto {

    private Long azonosito;
    private String megnevezes;

    public AutoMarkaListazasDto(AutoMarkaSzotar entity){
        this.azonosito=entity.getAzonosito();
        this.megnevezes=entity.getMegnevezes();
    }
}
