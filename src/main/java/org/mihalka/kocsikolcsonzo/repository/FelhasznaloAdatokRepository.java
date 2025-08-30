package org.mihalka.kocsikolcsonzo.repository;

import jakarta.validation.constraints.NotBlank;
import org.mihalka.kocsikolcsonzo.model.entity.FelhasznaloAdatai;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FelhasznaloAdatokRepository extends JpaRepository<FelhasznaloAdatai, Long> {

    // Keresés felhasználónév alapján
    Optional<FelhasznaloAdatai> findByFelhasznaloNev(@NotBlank(message = "Muszáj megadnia egy felhasználót") String name);

    // Keresés felhasználó ID alapján
    Optional<FelhasznaloAdatai> findByfelhasznaloID(Long id);
}
