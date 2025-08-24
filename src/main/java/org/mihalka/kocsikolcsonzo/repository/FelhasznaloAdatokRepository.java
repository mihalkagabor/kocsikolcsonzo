package org.mihalka.kocsikolcsonzo.repository;

import org.mihalka.kocsikolcsonzo.model.entity.FelhasznaloAdatai;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FelhasznaloAdatokRepository extends JpaRepository<FelhasznaloAdatai,Long> {
}
