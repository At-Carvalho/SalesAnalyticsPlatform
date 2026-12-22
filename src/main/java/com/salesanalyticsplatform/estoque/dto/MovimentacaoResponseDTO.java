
package com.salesanalyticsplatform.estoque.dto;

import com.salesanalyticsplatform.estoque.TipoMovimentacao;
import java.time.LocalDateTime;

public record MovimentacaoResponseDTO(

        Long id,
        Long produtoId,
        String produtoNome,
        String produtoCodigo,
        TipoMovimentacao tipo,
        Integer quantidade,
        LocalDateTime dataMovimentacao,
        String motivo,
        Integer saldoAnterior,
        Integer saldoPosterior

) {}
