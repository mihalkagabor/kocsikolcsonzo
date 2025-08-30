package org.mihalka.kocsikolcsonzo.model.dto;

import lombok.Data;

@Data // Lombok: getter/setter, equals, hashCode, toString
public class AutoMarkaLetrhozasDto {

    // Az autómárka neve (pl. BMW, Audi, Mercedes)
    private String megnevezes;

    // Flag, hogy az adott márka engedélyezett-e a rendszerben
    private Boolean engedelyezettE;
}
