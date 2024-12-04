package com.husj.farmacia.verificacion_cruzada.infraestructure.input.Meds;

import java.util.List;

import org.mapstruct.Mapper;
import org.springframework.context.annotation.Configuration;

import com.husj.farmacia.verificacion_cruzada.data.Med;

@Configuration
@Mapper(componentModel = "spring")
public interface MedDTOsMapper {
    Med requestMedToMedModel(MedRequestDTO medRequestDTO);

    MedResponseDTO medModelToMedResponseDTO(Med med);

    List<MedResponseDTO> medModelListTMedResponseDTOs(List<Med> meds);

}