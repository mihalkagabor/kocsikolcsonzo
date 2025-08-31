package org.mihalka.kocsikolcsonzo.repository;

import org.mihalka.kocsikolcsonzo.model.entity.FelhasznaloAdatai;
import org.mihalka.kocsikolcsonzo.model.entity.RefreshTokenEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshTokenEntity, Long> {

    // Megkeres egy refresh tokent a token érték alapján
    Optional<RefreshTokenEntity> findByToken(String token);

    // Törli az összes refresh tokent egy adott felhasználóhoz
    void deleteByUser(FelhasznaloAdatai felhasznalo);

}
