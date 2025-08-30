package org.mihalka.kocsikolcsonzo.repository;

import org.mihalka.kocsikolcsonzo.model.entity.AutoMarkaSzotar;
import org.mihalka.kocsikolcsonzo.model.entity.AutoTipusSzotar;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AutoTipusRepository extends JpaRepository<AutoTipusSzotar, Long> {

    // Keresés a megnevezés alapján, kis- és nagybetűtől függetlenül
    List<AutoTipusSzotar> findByMegnevezesContainingIgnoreCase(String megnevezes);

    // Keresés az autótípusok között a márka azonosítója alapján
    List<AutoTipusSzotar> findByAutoMarkaAzonosito(Long automarkaId);

    // Keresés név és márka kombináció alapján
    Optional<AutoTipusSzotar> findByMegnevezesAndAutoMarka(String megnevezes, AutoMarkaSzotar autoMarka);

    // Keresés csak név alapján
    Optional<AutoTipusSzotar> findByMegnevezes(String megnevezes);

}
