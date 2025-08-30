package org.mihalka.kocsikolcsonzo.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.mihalka.kocsikolcsonzo.model.dto.AutoMarkaLetrhozasDto;

import java.util.ArrayList;
import java.util.List;

/**
 * {@code AutoMarkaSzotar} az autó márkák adatait tárolja.
 * <p>
 * Minden márkához tartozhat több autótípus (OneToMany kapcsolat).
 * </p>
 */
@Entity
@Getter
@Setter
@Table(name="auto_marka_szotar")
@NoArgsConstructor
public class AutoMarkaSzotar {

    // Auto-increment azonosító minden márkához
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="azonosito")
    private Long azonosito;

    // Márka neve (nem lehet üres)
    @NotBlank(message = "Nem lehet üres a megnevezés mező")
    @Column(name = "megnevezes")
    private String megnevezes;

    // Aktív-e státusz (nem lehet üres)
    @NotNull(message = "Nem lehet üres a mező")
    @Column(name = "engedelyezett_e")
    private Boolean engedelyezettE;

    // Kapcsolat az autótípusokkal (OneToMany)
    @OneToMany(mappedBy = "autoMarka")
    private List<AutoTipusSzotar> autoTipus = new ArrayList<>();

    /**
     * Konstruktor DTO alapján új AutoMarkaSzotar létrehozásához.
     *
     * @param dto AutoMarkaLetrhozasDto objektum
     */
    public AutoMarkaSzotar(AutoMarkaLetrhozasDto dto){
        this.megnevezes = dto.getMegnevezes();
        this.engedelyezettE = dto.getEngedelyezettE();
    }
}
