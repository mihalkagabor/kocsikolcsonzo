package org.mihalka.kocsikolcsonzo.model.dto;

import lombok.Data;

@Data // Lombok: getter/setter, equals, hashCode, toString automatikus generálása
public class AutoTipusLetrehozasDto {

    // Az autótípus megnevezése (pl. "A6", "Corolla")
    private String megnevezes;

    // Annak az autómárkának az azonosítója, amelyhez a típus tartozik
    private Long autoMarka;
}
