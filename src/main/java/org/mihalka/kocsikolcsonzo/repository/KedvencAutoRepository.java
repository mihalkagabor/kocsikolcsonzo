package org.mihalka.kocsikolcsonzo.repository;

import org.mihalka.kocsikolcsonzo.model.entity.FelhasznaloAdatai;
import org.mihalka.kocsikolcsonzo.model.entity.KedvencAutoTabla;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;

@Repository
public interface KedvencAutoRepository extends JpaRepository<KedvencAutoTabla,Long> {
    Collection<KedvencAutoTabla> findByFelhasznaloAdatai_FelhasznaloID(Long id);
    KedvencAutoTabla findByFelhasznaloAdatai(FelhasznaloAdatai felhasznalo) ;
}
