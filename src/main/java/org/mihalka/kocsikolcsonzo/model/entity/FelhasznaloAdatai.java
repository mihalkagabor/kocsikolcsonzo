package org.mihalka.kocsikolcsonzo.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.mihalka.kocsikolcsonzo.model.dto.FelhasznaloAdatLetrehozasDTO;
import org.mihalka.kocsikolcsonzo.model.enums.FelhasznaloTipusa;

import java.util.ArrayList;
import java.util.List;

/**
 * {@code FelhasznaloAdatai} entitás a felhasználók adatait tárolja.
 * <p>
 * Tartalmazza a felhasználó nevét, típusát, jelszavát,
 * státuszait, valamint kapcsolódó kedvenc autókat és refresh tokeneket.
 * </p>
 */
@Entity
@Getter
@Setter
@Table(name="felhasznalo_adatai")
@NoArgsConstructor
public class FelhasznaloAdatai {

    // Felhasználó azonosító (auto-increment)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="felhasznalo_id")
    private Long felhasznaloID;

    // Felhasználó neve (nem lehet üres)
    @NotBlank(message = "Nem lehet üres a felhasználó név mező")
    @Column(name = "felhasznalo_nev")
    private String felhasznaloNev;

    // Felhasználó típusa (ADMIN, USER, stb.)
    @NotNull(message = "Nem lehet üres a felhasználó típusa")
    @Column(name = "felhasznalo_tipusa")
    @Enumerated(EnumType.STRING)
    private FelhasznaloTipusa felhasznaloTipusa;

    // Teljes név (nem lehet üres)
    @NotBlank(message = "Nem lehet üres a teljes név mező")
    @Column(name = "teljes_nev")
    private String teljesNev;

    // Jelszó (nem lehet üres)
    @NotBlank(message = "Nem lehet üres a jelszó mező")
    @Column(name = "jelszo")
    private String jelszo;

    // Sikertelen bejelentkezések száma
    @Column(name = "sikertelen_bejelentkezes")
    private Integer sikertelenBejelentkezes = 0;

    // Felhasználó törlési igénye
    @Column(name = "torlesi_igeny")
    private Boolean torlesIgeny;

    // Aktív-e státusz
    @NotNull(message = "Nem lehet üres az aktív-e státusz jelző")
    @Column(name = "aktiv_e")
    private Boolean aktivE;

    // Kapcsolat a kedvenc autókkal (OneToMany)
    @OneToMany(mappedBy ="felhasznaloAdatai", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<KedvencAutoTabla> kedvencAuto = new ArrayList<>();

    // Kapcsolat a refresh tokenekkel (OneToMany)
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<RefreshTokenEntity> refreshToken = new ArrayList<>();

    /**
     * Konstruktor DTO alapján.
     * <p>
     * Beállítja az alapértelmezett értékeket, pl. felhasználói típus USER,
     * aktív státusz true és törlési igény false.
     * </p>
     *
     * @param dto FelhasznaloAdatLetrehozasDTO objektum
     */
    public FelhasznaloAdatai(FelhasznaloAdatLetrehozasDTO dto){
        this.felhasznaloNev = dto.getFelhasznaloNev();
        if(dto.getFelhasznaloTipusa() == null){
            this.felhasznaloTipusa = FelhasznaloTipusa.USER; // alapértelmezett USER
        } else {
            this.felhasznaloTipusa = dto.getFelhasznaloTipusa();
        }
        this.teljesNev = dto.getTeljesNev();
        this.aktivE = true; // alapértelmezett aktív
        this.jelszo = dto.getJelszo();
        this.torlesIgeny = false; // alapértelmezett törlési igény
    }
}
