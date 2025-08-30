package org.mihalka.kocsikolcsonzo.model.dto;

import lombok.Data;

@Data // Lombok: getter/setter, equals, hashCode, toString
public class AutoMarkaModositasDto {

    // Az autómárka új neve (pl. BMW → BMW Group)
    private String megnevezes;

    // Flag, hogy az adott márka engedélyezett maradjon-e a rendszerben
    private Boolean engedelyezettE;
}
