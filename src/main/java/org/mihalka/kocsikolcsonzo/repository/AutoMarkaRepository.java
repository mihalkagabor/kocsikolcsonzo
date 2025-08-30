package org.mihalka.kocsikolcsonzo.repository;

import org.mihalka.kocsikolcsonzo.model.entity.AutoMarkaSzotar;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * {@code AutoMarkaRepository} interfész a {@link AutoMarkaSzotar} entitás
 * CRUD műveleteinek kezelésére.
 * <p>
 * A JpaRepository biztosítja az alapvető adatbázis-műveleteket,
 * mint például mentés, lekérés, törlés és frissítés.
 * </p>
 */
@Repository
public interface AutoMarkaRepository extends JpaRepository<AutoMarkaSzotar, Long> {
}
