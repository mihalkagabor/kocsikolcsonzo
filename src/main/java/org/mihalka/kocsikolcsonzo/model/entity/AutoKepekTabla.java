package org.mihalka.kocsikolcsonzo.model.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * {@code AutoKepekTabla} az autókhoz tartozó képeket tárolja az adatbázisban.
 */
@Entity
@Getter
@Setter
@Table(name="auto_kepek_tabla")
@NoArgsConstructor
public class AutoKepekTabla {

    // Auto-increment azonosító minden képhez
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="azonosito")
    private Long azonosito;

    // Kép bináris tartalma (LONGBLOB), lazy betöltéssel
    @Lob
    @Basic(fetch = FetchType.LAZY)
    @Column(name = "kep_tartalom", nullable = false, columnDefinition = "LONGBLOB")
    private byte[] kepTartalom;

    // Kapcsolat a KedvencAutoTabla entitással (Many-to-One)
    @ManyToOne
    @JoinColumn(name = "kedvenc_auto_azonosito", nullable = false)
    private KedvencAutoTabla kedvencAuto;
}
