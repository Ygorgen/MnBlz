package com.mnbeleza.Controller.Mappers;

import com.mnbeleza.Controller.Dto.ProfissionalDto;
import com.mnbeleza.Model.Profissional;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProfissionalMapper {
    Profissional toEntity(ProfissionalDto profissionalDto);

    ProfissionalDto toDTO(Profissional profissional);
}
