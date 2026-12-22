package com.salesanalyticsplatform.produto;

import com.salesanalyticsplatform.produto.dto.ProdutoRequestDTO;
import com.salesanalyticsplatform.produto.dto.ProdutoResponseDTO;
import org.springframework.stereotype.Component;

@Component
public class ProdutoMapper {

    public Produto toEntity(ProdutoRequestDTO dto) {
        Produto produto = new Produto();

        produto.setNome(dto.nome());
        produto.setDescricao(dto.descricao());
        produto.setCodigo(dto.codigo());
        produto.setPreco(dto.preco());
        produto.setEstoqueMinimo(dto.estoqueMinimo());

        return produto;
    }

    public ProdutoResponseDTO toResponseDTO(Produto produto) {

        return new ProdutoResponseDTO(
                produto.getId(),
                produto.getNome(),
                produto.getDescricao(),
                produto.getCodigo(),
                produto.getPreco(),
                produto.getEstoqueAtual(),
                produto.getEstoqueMinimo(),
                produto.getDataCadastro(),
                produto.getAtivo()
        );
    }
}