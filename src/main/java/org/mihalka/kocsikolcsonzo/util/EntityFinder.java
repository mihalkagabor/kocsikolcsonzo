package org.mihalka.kocsikolcsonzo.util;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.mihalka.kocsikolcsonzo.model.entity.*;
import org.mihalka.kocsikolcsonzo.repository.*;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class EntityFinder {
    private final KedvencAutoRepository kedvencAutoRepository;
    private final AutoTipusRepository autoTipusRepository;
    private final FelhasznaloAdatokRepository felhasznaloAdatokRepository;
    private final AutoMarkaRepository autoMarkaRepository;
    private final AutoKepekRepository autoKepekRepository;

    public KedvencAutoTabla getKedvencAuto(Long id) {
        return kedvencAutoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Kedvenc autó nem található id=" + id));
    }

    public AutoTipusSzotar getAutoTipus(Long id) {
        return autoTipusRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Autótípus nem található id=" + id));
    }

    public FelhasznaloAdatai getFelhasznalo(Long id) {
        return felhasznaloAdatokRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Felhasználó nem található id=" + id));
    }

    public AutoMarkaSzotar getAutoMarka(Long id) {
        return autoMarkaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Felhasználó nem található id=" + id));
    }
    public AutoKepekTabla getAutoKep(Long id) {
        return autoKepekRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Felhasználó nem található id=" + id));
    }

}
