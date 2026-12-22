
package com.salesanalyticsplatform.produto;

import org.springframework.stereotype.Service;
import java.util.List;

import com.salesanalyticsplatform.produto.dto.ProdutoRequestDTO;
import com.salesanalyticsplatform.produto.dto.ProdutoResponseDTO;
import com.salesanalyticsplatform.exception.*;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;
    private final ProdutoMapper produtoMapper;

    public ProdutoService(
            ProdutoRepository produtoRepository,
            ProdutoMapper produtoMapper) {

        this.produtoRepository = produtoRepository;
        this.produtoMapper = produtoMapper;
    }

    public ProdutoResponseDTO salvar(ProdutoRequestDTO dto) {

        if (produtoRepository.existsByCodigo(dto.codigo())) {
            throw new RecursoDuplicadoException(
                    "Erro: este código já está cadastrado");
        }

        Produto produto = produtoMapper.toEntity(dto);

        Produto produtoSalvo = produtoRepository.save(produto);

        return produtoMapper.toResponseDTO(produtoSalvo);
    }

    public List<ProdutoResponseDTO> listarTodos() {

        return produtoRepository.findByAtivoTrue()
                .stream()
                .map(produtoMapper::toResponseDTO)
                .toList();
    }

    public List<ProdutoResponseDTO> listarInativos() {

        return produtoRepository.findByAtivoFalse()
                .stream()
                .map(produtoMapper::toResponseDTO)
                .toList();
    }

    public ProdutoResponseDTO buscarPorId(Long id) {

        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "Erro: o produto não foi encontrado"));

        return produtoMapper.toResponseDTO(produto);
    }

    public ProdutoResponseDTO atualizar(
            Long id, ProdutoRequestDTO dto) {

        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "Erro: o produto não foi encontrado"));

        if (!produto.getAtivo()) {
            throw new OperacaoNaoPermitidaException(
                    "Erro: não é possível atualizar um produto inativo");
        }

        if (produtoRepository.existsByCodigoAndIdNot(
                dto.codigo(), id)) {

            throw new RecursoDuplicadoException(
                    "Erro: este código já pertence a outro produto");
        }

        produto.setNome(dto.nome());
        produto.setDescricao(dto.descricao());
        produto.setCodigo(dto.codigo());
        produto.setPreco(dto.preco());
        produto.setEstoqueMinimo(dto.estoqueMinimo());

        Produto produtoAtualizado = produtoRepository.save(produto);

        return produtoMapper.toResponseDTO(produtoAtualizado);
    }

    public void desativar(Long id) {

        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "Erro: o produto não foi encontrado"));

        if (!produto.getAtivo()) {
            throw new OperacaoNaoPermitidaException(
                    "Erro: não é possível desativar um produto inativo");
        }

        produto.setAtivo(false);
        produtoRepository.save(produto);
    }

    public void reativar(Long id) {

        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "Erro: o produto não foi encontrado"));

        if (produto.getAtivo()) {
            throw new OperacaoNaoPermitidaException(
                    "Erro: não é possível reativar um produto que já está ativo");
        }

        produto.setAtivo(true);
        produtoRepository.save(produto);
    }
}