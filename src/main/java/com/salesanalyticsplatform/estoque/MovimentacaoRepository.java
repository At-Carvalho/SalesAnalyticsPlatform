
package com.salesanalyticsplatform.estoque;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MovimentacaoRepository
        extends JpaRepository<Movimentacao, Long> {

    List<Movimentacao> findByProdutoIdOrderByDataMovimentacaoDesc(
            Long produtoId);

    List<Movimentacao> findAllByOrderByDataMovimentacaoDesc();

    List<Movimentacao> findByProdutoIdAndTipoOrderByDataMovimentacaoDesc(
            Long produtoId, TipoMovimentacao tipo);
}
