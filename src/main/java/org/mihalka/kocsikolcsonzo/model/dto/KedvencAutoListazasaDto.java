package org.mihalka.kocsikolcsonzo.model.dto;

import lombok.Data;
import org.mihalka.kocsikolcsonzo.model.entity.KedvencAutoTabla;
import org.mihalka.kocsikolcsonzo.model.enums.Uzemanyag;

@Data // Lombok: automatikusan generál getter, setter, toString, equals, hashCode

public class KedvencAutoListazasaDto {

    // Egyedi azonosító a kedvenc autó rekordhoz
    private Long azonosito;

    // Autó évjárata
    private Integer evjarat;

    // Autó színe
    private String szin;

    // Üzemanyag típusa (ENUM)
    private Uzemanyag uzemanyag;

    // Autó típusa (pl. Civic, Focus)
    private String autoTipus;

    // Autó gyártója (pl. Honda, Ford)
    private String autoGyarto;

    // Konstruktor: entity-ből hozza létre a DTO-t
    public KedvencAutoListazasaDto(KedvencAutoTabla entity){
        this.azonosito = entity.getAzonosito();
        this.evjarat = entity.getEvjarat();
        this.szin = entity.getSzin();
        this.uzemanyag = entity.getUzemanyag();
        this.autoTipus = entity.getAutoTipus().getMegnevezes();
        this.autoGyarto = entity.getAutoTipus().getAutoMarka().getMegnevezes();
    }
}
