package com.salesanalyticsplatform.produto.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ProdutoResponseDTO(

        Long id,
        String nome,
        String descricao,
        String codigo,
        BigDecimal preco,
        Integer estoqueAtual,
        Integer estoqueMinimo,
        LocalDateTime dataCadastro,
        Boolean ativo

) {}