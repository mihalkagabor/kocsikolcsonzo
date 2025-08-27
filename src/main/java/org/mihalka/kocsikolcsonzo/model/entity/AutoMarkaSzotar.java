package org.mihalka.kocsikolcsonzo.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.UniqueElements;
import org.mihalka.kocsikolcsonzo.model.dto.AutoMarkaLetrhozasDto;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name="auto_marka_szotar")
@NoArgsConstructor
public class AutoMarkaSzotar {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="azonosito")
    private Long azonosito;

    @NotBlank(message = "Nem lehet üres a megnevezés  mező")
    @Column(name = "megnevezes")
    private String megnevezes;

    @NotNull(message = "Nem lehet üres a mező")
    @Column(name = "engedelyezett_e")
    private Boolean engedelyezettE;

    @OneToMany(mappedBy = "autoMarka", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<AutoTipusSzotar> autoTipus=new ArrayList<>();

    public AutoMarkaSzotar(AutoMarkaLetrhozasDto dto){
        this.megnevezes=dto.getMegnevezes();
        this.engedelyezettE=dto.getEngedelyezettE();
    }
}
