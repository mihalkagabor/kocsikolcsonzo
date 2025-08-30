package org.mihalka.kocsikolcsonzo.model.dto;

import lombok.Data;
import org.mihalka.kocsikolcsonzo.model.entity.AutoKepekTabla;

import java.util.Base64;

@Data // Lombok: getter/setter, equals, hashCode, toString generálása
public class AutoKepListazasDto {

    // A kép egyedi azonosítója
    private Long azonosito;

    // Annak az autónak az ID-ja, amelyhez a kép tartozik
    private Long kedvencAutoId;

    // A kép bináris tartalma Base64 stringként (frontend könnyen fel tudja használni pl. <img>-ben)
    private String kepTartalom;

    // Konstruktor: entitásból tölti be az adatokat
    public AutoKepListazasDto(AutoKepekTabla entity) {
        this.azonosito = entity.getAzonosito();
        this.kedvencAutoId = entity.getKedvencAuto().getAzonosito();
        // Byte tömb -> Base64 string konverzió
        this.kepTartalom = Base64.getEncoder().encodeToString(entity.getKepTartalom());
    }
}
