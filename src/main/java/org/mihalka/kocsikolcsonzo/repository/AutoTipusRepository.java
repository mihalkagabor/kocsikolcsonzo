package org.mihalka.kocsikolcsonzo.repository;

import org.mihalka.kocsikolcsonzo.model.entity.AutoTipusSzotar;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AutoTipusRepository extends JpaRepository<AutoTipusSzotar,Long> {
    List<AutoTipusSzotar> findByMegnevezesContainingIgnoreCase(String megnevezes);
    List<AutoTipusSzotar> findByAutoMarkaAzonosito(Long automarkaId);

}

