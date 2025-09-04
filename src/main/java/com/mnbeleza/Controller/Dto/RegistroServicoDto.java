package com.mnbeleza.Controller.Dto;

import java.time.LocalDate;

public record RegistroServicoDto(
        Long id,
        Long profissionalId,
        Double valorTotal,
        Double valorProfissional,
        Double valorSalao,
        String nomeCliente,
        String telefoneCliente
) {}
