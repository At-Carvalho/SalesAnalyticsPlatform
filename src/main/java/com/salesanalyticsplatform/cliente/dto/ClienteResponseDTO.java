package com.salesanalyticsplatform.cliente.dto;

import java.time.LocalDateTime;

public record ClienteResponseDTO(

        Long id,
        String nome,
        String email,
        String cpfCnpj,
        String telefone,
        String endereco,
        LocalDateTime dataCadastro,
        Boolean ativo

) {}