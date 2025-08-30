package org.mihalka.kocsikolcsonzo.model.dto;

import lombok.Data;

@Data // Lombok: automatikus getter, setter, equals, hashCode, toString generálása
public class AutoTipusModositasDto {

    // Az autótípus új megnevezése (pl. "A6", "Corolla")
    private String megnevezes;

    // Az autótípushoz tartozó új autómárka azonosítója
    private Long autoMarka;
}
