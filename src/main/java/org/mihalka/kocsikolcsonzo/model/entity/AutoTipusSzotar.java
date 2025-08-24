package org.mihalka.kocsikolcsonzo.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.UniqueElements;
import org.mihalka.kocsikolcsonzo.model.dto.AutoTipusLetrehozasDto;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name="auto_tipus_szotar")
@NoArgsConstructor
public class AutoTipusSzotar {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="azonosito")
    private Long azonosito;

    @NotBlank(message = "Nem lehet üres a megnevezés  mező")
    @Column(name = "megnevezes")
    private String megnevezes;

    @ManyToOne
    @JoinColumn(name = "auto_marka_id", nullable = false)
    private AutoMarkaSzotar autoMarka;

    @OneToMany(mappedBy = "autoTipus",  cascade = CascadeType.ALL,orphanRemoval = true)
    private List<KedvencAutoTabla> kedvencAuto=new ArrayList<>();

    public AutoTipusSzotar(AutoTipusLetrehozasDto dto,AutoMarkaSzotar entity){
        this.megnevezes=dto.getMegnevezes();
        this.autoMarka=entity;
    }
}
