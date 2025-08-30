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

/**
 * {@code KedvencAutoTabla} entitás a felhasználók kedvenc autóit tárolja.
 * <p>
 * Minden rekord tartalmazza az autó évjáratát, színét, üzemanyag típusát,
 * az autó típusára (AutoTipusSzotar) és a tulajdonosra (FelhasznaloAdatai) mutató kapcsolatot.
 * </p>
 */
@Entity
@Getter
@Setter
@Table(name="kedvenc_autok_tabla")
@NoArgsConstructor
public class KedvencAutoTabla {

    // Autó azonosító (auto-increment)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="azonosito")
    private Long azonosito;

    // Évjárat (nem lehet üres)
    @NotNull(message = "Nem lehet üres az évjárat mező")
    @Column(name = "evjarat")
    private Integer evjarat;

    // Szín (nem lehet üres)
    @NotBlank(message = "Nem lehet üres a szín mező")
    @Column(name = "szin")
    private String szin;

    // Üzemanyag típus (ENUM, nem lehet üres)
    @NotNull(message = "Nem lehet üres az üzemanyag mező")
    @Column(name = "uzemanyag")
    @Enumerated(EnumType.STRING)
    private Uzemanyag uzemanyag;

    // Kapcsolat az autó típusával (ManyToOne)
    @ManyToOne
    @JoinColumn(name = "auto_tipus_azonosito", nullable = false)
    private AutoTipusSzotar autoTipus;

    // Kapcsolat a tulajdonos felhasználóval (ManyToOne)
    @ManyToOne
    @JoinColumn(name = "felhasznalo_azonosito", nullable = false)
    private FelhasznaloAdatai felhasznaloAdatai;

    // Kapcsolat az autóhoz tartozó képekkel (OneToMany)
    @OneToMany(mappedBy = "kedvencAuto")
    private List<AutoKepekTabla> autoKepek = new ArrayList<>();

    /**
     * Konstruktor DTO és kapcsolódó entitások alapján.
     * <p>
     * Beállítja az autó évjáratát, színét, üzemanyag típusát,
     * valamint a kapcsolódó AutoTipusSzotar és FelhasznaloAdatai entitásokat.
     * </p>
     *
     * @param dto DTO a kedvenc autó létrehozásához
     * @param autoTipus Kapcsolódó autó típus entitás
     * @param felhasznaloAdatai Tulajdonos felhasználó entitás
     */
    public KedvencAutoTabla(KedvencAutoLetrehozasDto dto, AutoTipusSzotar autoTipus, FelhasznaloAdatai felhasznaloAdatai){
        this.evjarat = dto.getEvjarat();
        this.szin = dto.getSzin();
        this.uzemanyag = Uzemanyag.valueOf(dto.getUzemanyag());
        this.autoTipus = autoTipus;
        this.felhasznaloAdatai = felhasznaloAdatai;
    }
}
