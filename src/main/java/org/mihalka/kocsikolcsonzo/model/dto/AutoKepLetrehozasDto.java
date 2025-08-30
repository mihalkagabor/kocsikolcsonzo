package org.mihalka.kocsikolcsonzo.model.dto;

import lombok.Data;

@Data // Lombok: getter/setter, equals, hashCode, toString generálása
public class AutoKepLetrehozasDto {

    // Annak az autó ID-ja, amihez a kép tartozik
    private Long kedvencAutoId;

    // A kép bináris tartalma byte tömbként (feltöltött fájl)
    private byte[] kepTartalom;
}
