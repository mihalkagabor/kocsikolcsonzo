package org.mihalka.kocsikolcsonzo.service;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.mihalka.kocsikolcsonzo.model.dto.AutoMarkaLetrhozasDto;
import org.mihalka.kocsikolcsonzo.model.dto.AutoMarkaListazasDto;
import org.mihalka.kocsikolcsonzo.model.dto.AutoMarkaModositasDto;
import org.mihalka.kocsikolcsonzo.model.entity.AutoMarkaSzotar;
import org.mihalka.kocsikolcsonzo.repository.AutoMarkaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class AutoMarkaService {

    private final AutoMarkaRepository autoMarkaRepository;

    @Autowired
    public AutoMarkaService(AutoMarkaRepository autoMarkaRepository) {
        this.autoMarkaRepository = autoMarkaRepository;
    }

    public void autoMarkaLetrehozas(AutoMarkaLetrhozasDto dto){
        AutoMarkaSzotar entity = new AutoMarkaSzotar (dto);
        autoMarkaRepository.save(entity);
    }

    public List<AutoMarkaListazasDto> autoMarkaListazas(){
        return autoMarkaRepository.findAll().stream()
                .sorted(Comparator.comparing(AutoMarkaSzotar::getMegnevezes))
                .map(AutoMarkaListazasDto::new)
                .collect(Collectors.toList());
    }
    public void autoMarkaTorles(Long id){
        if(!autoMarkaRepository.existsById(id)){
            throw new EntityNotFoundException("Nem található ilyen ID: " +id);
        }
        autoMarkaRepository.deleteById(id);
    }

    public void autoMarkaModositas(Long id, AutoMarkaModositasDto dto){
        AutoMarkaSzotar autoMarka=autoMarkaRepository.findById(id)
                .orElseThrow(()-> new EntityNotFoundException("Nincs ilyen automarka"+id));

        if(dto.getMegnevezes()!=null)autoMarka.setMegnevezes(dto.getMegnevezes());
        if(dto.getEngedelyezettE()!=null)autoMarka.setEngedelyezettE(dto.getEngedelyezettE());
        autoMarkaRepository.save(autoMarka);
    }
}
