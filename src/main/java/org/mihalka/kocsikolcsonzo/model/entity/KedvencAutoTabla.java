package org.mihalka.kocsikolcsonzo.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.mihalka.kocsikolcsonzo.model.dto.KedvencAutoLetrehozasDto;
import org.mihalka.kocsikolcsonzo.model.enums.Uzemanyag;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name="kedvenc_autok_tabla")
@NoArgsConstructor
public class KedvencAutoTabla {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="azonosito")
    private Long azonosito;

    @NotNull(message = "Nem lehet üres az évjárat mező")
    @Column(name = "evjarat")
    private Integer evjarat;

    @NotBlank(message = "Nem lehet üres a szín mező")
    @Column(name = "szin")
    private String szin;

    @NotNull(message = "Nem lehet üres az üzemanyag mező")
    @Column(name = "uzemanyag")
    @Enumerated(EnumType.STRING)
    private Uzemanyag uzemanyag;

    @ManyToOne
    @JoinColumn(name = "auto_tipus_azonosito", nullable = false)
    private AutoTipusSzotar autoTipus;

    @ManyToOne
    @JoinColumn(name = "felhasznalo_azonosito",nullable = false)
    private FelhasznaloAdatai felhasznaloAdatai;

    @OneToMany(mappedBy = "kedvencAuto")
    private List<AutoKepekTabla> autoKepek=new ArrayList<>();

    public KedvencAutoTabla(KedvencAutoLetrehozasDto dto, AutoTipusSzotar autoTipus, FelhasznaloAdatai felhasznaloAdatai){
        this.evjarat=dto.getEvjarat();
        this.szin=dto.getSzin();
        this.uzemanyag= Uzemanyag.valueOf(dto.getUzemanyag());
        this.autoTipus=autoTipus;
        this.felhasznaloAdatai=felhasznaloAdatai;
    }
}
