
package com.salesanalyticsplatform.estoque.dto;

import com.salesanalyticsplatform.estoque.TipoMovimentacao;
import jakarta.validation.constraints.*;

public record MovimentacaoRequestDTO(

        @NotNull(message = "Erro: o ID do produto é obrigatório")
        @Positive(message = "Erro: o ID do produto deve ser positivo")
        Long produtoId,

        @NotNull(message = "Erro: o tipo de movimentação é obrigatório")
        TipoMovimentacao tipo,

        @NotNull(message = "Erro: a quantidade é obrigatória")
        @Positive(message = "Erro: a quantidade deve ser maior que zero")
        Integer quantidade,

        @NotBlank(message = "Erro: o motivo da movimentação é obrigatório")
        @Size(max = 255, message = "Erro: o motivo deve ter no máximo 255 caracteres")
        String motivo

) {}
