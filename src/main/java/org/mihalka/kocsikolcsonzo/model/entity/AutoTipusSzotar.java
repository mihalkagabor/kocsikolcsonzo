package org.mihalka.kocsikolcsonzo.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.mihalka.kocsikolcsonzo.model.dto.AutoTipusLetrehozasDto;

import java.util.ArrayList;
import java.util.List;

/**
 * {@code AutoTipusSzotar} az autótípusok adatait tárolja.
 * <p>
 * Minden típushoz tartozik egy márka (ManyToOne),
 * és több kedvenc autó is kapcsolódhat hozzá (OneToMany).
 * </p>
 */
@Entity
@Getter
@Setter
@Table(name="auto_tipus_szotar")
@NoArgsConstructor
public class AutoTipusSzotar {

    // Auto-increment azonosító minden típushoz
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="azonosito")
    private Long azonosito;

    // Típus neve (nem lehet üres)
    @NotBlank(message = "Nem lehet üres a megnevezés mező")
    @Column(name = "megnevezes")
    private String megnevezes;

    // Kapcsolat a márkával (ManyToOne)
    @ManyToOne
    @JoinColumn(name = "auto_marka_id", nullable = false)
    private AutoMarkaSzotar autoMarka;

    // Kapcsolat a kedvenc autókkal (OneToMany)
    @OneToMany(mappedBy = "autoTipus", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<KedvencAutoTabla> kedvencAuto = new ArrayList<>();

    /**
     * Konstruktor DTO és márka entitás alapján.
     *
     * @param dto AutoTipusLetrehozasDto objektum
     * @param entity AutoMarkaSzotar entitás
     */
    public AutoTipusSzotar(AutoTipusLetrehozasDto dto, AutoMarkaSzotar entity){
        this.megnevezes = dto.getMegnevezes();
        this.autoMarka = entity;
    }
}
