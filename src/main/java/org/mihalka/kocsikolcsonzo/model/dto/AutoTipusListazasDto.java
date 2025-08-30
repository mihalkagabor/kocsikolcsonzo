package org.mihalka.kocsikolcsonzo.model.dto;

import lombok.Data;
import org.mihalka.kocsikolcsonzo.model.entity.AutoTipusSzotar;

@Data // Lombok: getter/setter, equals, hashCode, toString automatikus generálása
public class AutoTipusListazasDto {

    // Az autótípus egyedi azonosítója
    private Long azonosito;

    // Az autótípus megnevezése (pl. "A6", "Corolla")
    private String megnevezes;

    // Az adott autómárka azonosítója, amelyhez a típus tartozik
    private Long autoMarka;

    // Az adott autómárka neve (pl. "Audi", "Toyota")
    private String automarkaMegnevezes;

    /**
     * Konstruktor, amely feltölti a DTO mezőit az entitás adataiból.
     *
     * @param entity AutoTipusSzotar entitás
     */
    public AutoTipusListazasDto(AutoTipusSzotar entity) {
        this.azonosito = entity.getAzonosito();
        this.megnevezes = entity.getMegnevezes();
        this.autoMarka = entity.getAutoMarka().getAzonosito();
        this.automarkaMegnevezes = entity.getAutoMarka().getMegnevezes();
    }
}
