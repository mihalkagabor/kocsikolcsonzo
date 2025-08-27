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

@Entity
@Getter
@Setter
@Table(name="felhasznalo_adatai")
@NoArgsConstructor
public class FelhasznaloAdatai {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="felhasznalo_id")
    private Long felhasznaloID;

    @NotBlank(message = "Nem lehet üres a felhasználó név mező")
    @Column(name = "felhasznalo_nev")
    private String felhasznaloNev;

    @NotNull(message = "Nem lehet üres a felhasználó típusa")
    @Column(name = "felhasznalo_tipusa")
    @Enumerated(EnumType.STRING)
    private FelhasznaloTipusa felhasznaloTipusa;

    @NotBlank(message = "Nem lehet üres a teljes név mező")
    @Column(name = "teljes_nev")
    private String teljesNev;

    @NotBlank(message = "Nem lehet üres a teljes név mező")
    @Column(name = "jelszo")
    private String jelszo;

    @Column(name = "sikertelen_bejelentkezes")
    private Integer sikertelenBejelentkezes = 0;

    @Column(name = "torlesi_igeny")
    private Boolean torlesIgeny;

    @NotNull(message = "Nem lehet üres az aktív-e státusz jelző")
    @Column(name = "aktiv_e")
    private Boolean aktivE;

    @OneToMany(mappedBy ="felhasznaloAdatai", cascade = CascadeType.ALL,orphanRemoval = true)
    private List<KedvencAutoTabla> kedvencAuto=new ArrayList<>();

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<RefreshTokenEntity> refreshToken = new ArrayList<>();

    public FelhasznaloAdatai(FelhasznaloAdatLetrehozasDTO dto){
        this.felhasznaloNev= dto.getFelhasznaloNev();
        if(dto.getFelhasznaloTipusa() == null){
            this.felhasznaloTipusa = FelhasznaloTipusa.USER;
        }else{
            this.felhasznaloTipusa=dto.getFelhasznaloTipusa();
        }
        this.teljesNev = dto.getTeljesNev();
        this.aktivE =true;
        this.jelszo=dto.getJelszo();
        this.torlesIgeny=false;
    }


}
