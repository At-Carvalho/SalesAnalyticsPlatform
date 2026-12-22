
package com.salesanalyticsplatform.estoque;

import com.salesanalyticsplatform.estoque.dto.MovimentacaoResponseDTO;
import org.springframework.stereotype.Component;

@Component
public class MovimentacaoMapper {

    public MovimentacaoResponseDTO toResponseDTO(
            Movimentacao movimentacao) {

        return new MovimentacaoResponseDTO(
                movimentacao.getId(),
                movimentacao.getProduto().getId(),
                movimentacao.getProduto().getNome(),
                movimentacao.getProduto().getCodigo(),
                movimentacao.getTipo(),
                movimentacao.getQuantidade(),
                movimentacao.getDataMovimentacao(),
                movimentacao.getMotivo(),
                movimentacao.getSaldoAnterior(),
                movimentacao.getSaldoPosterior()
        );
    }
}
