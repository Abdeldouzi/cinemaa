package com.cinemaa.mapper;


import com.cinemaa.dto.SalleDTO;
import com.cinemaa.model.Salle;
import org.springframework.stereotype.Component;

@Component
public class SalleMapper {

    public SalleDTO toDTO(Salle salle) {
        if (salle == null) {
            return null;
        }
        SalleDTO dto = new SalleDTO();
        dto.setId(salle.getId());
        dto.setCapacite(salle.getCapacite());
        dto.setEquipement(salle.getEquipement());
        dto.setNom(salle.getNom());
        return dto;
    }
    public Salle toEntity(SalleDTO dto) {
        if (dto == null) {
            return null;
        }
        Salle salle = new Salle();
        salle.setId(dto.getId());
        salle.setEquipement(dto.getEquipement());
        salle.setCapacite(dto.getCapacite());
        salle.setNom(dto.getNom());
        return salle;
    }
}
