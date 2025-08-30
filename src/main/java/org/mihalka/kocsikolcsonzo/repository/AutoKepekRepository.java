package org.mihalka.kocsikolcsonzo.repository;

import org.mihalka.kocsikolcsonzo.model.entity.AutoKepekTabla;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * {@code AutoKepekRepository} interfész a {@link AutoKepekTabla} entitás
 * CRUD műveleteinek kezelésére.
 * <p>
 * A Spring Data JPA automatikusan implementálja az alapvető adatbázis-műveleteket
 * (mentés, lekérés, törlés, frissítés) a JpaRepository használatával.
 * </p>
 */
@Repository
public interface AutoKepekRepository extends JpaRepository<AutoKepekTabla, Long> {
}
