package org.mihalka.kocsikolcsonzo.repository;

import org.mihalka.kocsikolcsonzo.model.entity.AutoMarkaSzotar;
import org.mihalka.kocsikolcsonzo.model.entity.AutoTipusSzotar;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AutoTipusRepository extends JpaRepository<AutoTipusSzotar,Long> {
    List<AutoTipusSzotar> findByMegnevezesContainingIgnoreCase(String megnevezes);
    List<AutoTipusSzotar> findByAutoMarkaAzonosito(Long automarkaId);
    Optional<AutoTipusSzotar> findByMegnevezesAndAutoMarka(String megnevezes, AutoMarkaSzotar autoMarka);
    Optional<AutoTipusSzotar> findByMegnevezes(String megnevezes);

}

