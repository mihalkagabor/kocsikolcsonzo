package org.mihalka.kocsikolcsonzo.model.dto;

import lombok.Data;

@Data // Lombok: getter/setter, equals, hashCode, toString
public class AutoKepModositasDto {

    // A kép új tartalma bináris formátumban
    private byte[] kepTartalom;

    // Annak az autónak az ID-ja, amelyhez a kép tartozik
    private Long kedvencAutoId;
}
