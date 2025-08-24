package org.mihalka.kocsikolcsonzo.model.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name="auto_kepek_tabla")
@NoArgsConstructor
public class AutoKepekTabla {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="azonosito")
    private Long azonosito;


    @Lob
    @Basic(fetch = FetchType.LAZY)
    @Column(name = "kep_tartalom", nullable = false, columnDefinition = "LONGBLOB")
    private byte[] kepTartalom;

    @ManyToOne
    @JoinColumn(name = "kedvenc_auto_azonosito",nullable = false)
    private KedvencAutoTabla kedvencAuto;

}
