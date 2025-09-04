package com.mnbeleza.Controller.Mappers;

import com.mnbeleza.Controller.Dto.RegistroServicoDto;
import com.mnbeleza.Model.RegistroServico;

public interface RegistroServicoMapper {

    RegistroServico toEntity(RegistroServicoDto registroServicoDto);

    RegistroServicoDto toDto(RegistroServico registroServico);
}
