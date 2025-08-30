package org.mihalka.kocsikolcsonzo.model.dto;

import lombok.Data;
import org.mihalka.kocsikolcsonzo.model.entity.AutoMarkaSzotar;

@Data // Lombok: getter/setter, equals, hashCode, toString
public class AutoMarkaListazasDto {

    // Az autómárka azonosítója (adatbázis ID)
    private Long azonosito;

    // Az autómárka neve (pl. BMW, Audi)
    private String megnevezes;

    // Flag, hogy az adott márka engedélyezett-e a rendszerben
    private Boolean engedelyezettE;

    /**
     * Konstruktor, amely egy entitásból tölti fel a DTO mezőit.
     *
     * @param entity AutoMarkaSzotar entitás
     */
    public AutoMarkaListazasDto(AutoMarkaSzotar entity){
        this.azonosito = entity.getAzonosito();
        this.megnevezes = entity.getMegnevezes();
        this.engedelyezettE = entity.getEngedelyezettE();
    }
}
