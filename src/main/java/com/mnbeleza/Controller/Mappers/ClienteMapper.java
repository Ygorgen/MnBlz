package com.mnbeleza.Controller.Mappers;

import com.mnbeleza.Controller.Dto.ClienteDto;
import com.mnbeleza.Model.Cliente;

public interface ClienteMapper {

    Cliente toEntity(ClienteDto clienteDto);

    ClienteDto toDTO(Cliente cliente);
}
