package org.mihalka.kocsikolcsonzo.model.dto;

import lombok.Data;

@Data
public class AutoKepModositasDto {
    private byte[] kepTartalom;
    private Long kedvencAutoId;
}