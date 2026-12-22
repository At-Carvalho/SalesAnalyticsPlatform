
package com.salesanalyticsplatform.estoque;

import com.salesanalyticsplatform.estoque.dto.*;
import com.salesanalyticsplatform.exception.*;
import com.salesanalyticsplatform.produto.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MovimentacaoService {

    private final ProdutoRepository produtoRepository;
    private final MovimentacaoRepository movimentacaoRepository;
    private final MovimentacaoMapper movimentacaoMapper;

    public MovimentacaoService(
            ProdutoRepository produtoRepository,
            MovimentacaoRepository movimentacaoRepository,
            MovimentacaoMapper movimentacaoMapper) {

        this.produtoRepository = produtoRepository;
        this.movimentacaoRepository = movimentacaoRepository;
        this.movimentacaoMapper = movimentacaoMapper;
    }

    @Transactional
    public MovimentacaoResponseDTO registrar(MovimentacaoRequestDTO dto) {

        Produto produto = produtoRepository
                .buscarPorIdComBloqueio(dto.produtoId())
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "Erro: o produto não foi encontrado"));

        if (!produto.getAtivo()) {
            throw new OperacaoNaoPermitidaException(
                    "Erro: não é possível movimentar o estoque de um produto inativo");
        }

        Integer saldoAnterior = produto.getEstoqueAtual();

        switch (dto.tipo()) {

            case ENTRADA ->
                    produto.adicionarEstoque(dto.quantidade());

            case SAIDA ->
                    produto.retirarEstoque(dto.quantidade());

            case AJUSTE ->
                    produto.setEstoqueAtual(dto.quantidade());
        }

        Integer saldoPosterior = produto.getEstoqueAtual();

        Movimentacao movimentacao = new Movimentacao();

        movimentacao.setProduto(produto);
        movimentacao.setTipo(dto.tipo());
        movimentacao.setQuantidade(dto.quantidade());
        movimentacao.setMotivo(dto.motivo());
        movimentacao.setSaldoAnterior(saldoAnterior);
        movimentacao.setSaldoPosterior(saldoPosterior);

        Movimentacao movimentacaoSalva =
                movimentacaoRepository.save(movimentacao);

        return movimentacaoMapper.toResponseDTO(movimentacaoSalva);
    }

    @Transactional(readOnly = true)
    public List<MovimentacaoResponseDTO> listarPorProduto(Long produtoId) {

        if (!produtoRepository.existsById(produtoId)) {
            throw new RecursoNaoEncontradoException(
                    "Erro: o produto não foi encontrado");
        }

        return movimentacaoRepository
                .findByProdutoIdOrderByDataMovimentacaoDesc(produtoId)
                .stream()
                .map(movimentacaoMapper::toResponseDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<MovimentacaoResponseDTO> listarTodas() {

        return movimentacaoRepository
                .findAllByOrderByDataMovimentacaoDesc()
                .stream()
                .map(movimentacaoMapper::toResponseDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<MovimentacaoResponseDTO> listarPorProdutoETipo(
            Long produtoId, TipoMovimentacao tipo) {

        if (!produtoRepository.existsById(produtoId)) {
            throw new RecursoNaoEncontradoException(
                    "Erro: o produto não foi encontrado");
        }

        return movimentacaoRepository
                .findByProdutoIdAndTipoOrderByDataMovimentacaoDesc(
                        produtoId, tipo)
                .stream()
                .map(movimentacaoMapper::toResponseDTO)
                .toList();
    }
}
