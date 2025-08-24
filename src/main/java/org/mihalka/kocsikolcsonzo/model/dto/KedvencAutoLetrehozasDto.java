package org.mihalka.kocsikolcsonzo.model.dto;

import lombok.Data;

@Data
public class KedvencAutoLetrehozasDto {

    private Integer evjarat;
    private String szin;
    private String uzemanyag;
    private Long autoTipus;
    private Long felhasznaloAdatai;
}
