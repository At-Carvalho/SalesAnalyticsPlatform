package com.salesanalyticsplatform.produto;


import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import com.salesanalyticsplatform.exception.*;

@Entity
public class Produto {

    // ATRIBUTOS

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String nome;

    @Column(nullable = false, length = 255)
    private String descricao;

    @Column(nullable = false, unique = true, length = 50)
    private String codigo;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal preco;

    @Column(nullable = false)
    private Integer estoqueAtual = 0;

    @Column(nullable = false)
    private Integer estoqueMinimo = 0;

    @Column(nullable = false, updatable = false)
    private LocalDateTime dataCadastro;

    @PrePersist
    protected void prePersist() {
        dataCadastro = LocalDateTime.now();
    }

    @Column(nullable = false)
    private Boolean ativo = true;

    // GETTERS E SETTERS

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public void setPreco(BigDecimal preco) {
        this.preco = preco;
    }

    public Integer getEstoqueAtual() {
        return estoqueAtual;
    }

    public void setEstoqueAtual(Integer novoSaldo) {
        if (novoSaldo == null || novoSaldo < 0) {
            throw new OperacaoNaoPermitidaException(
                    "Erro: o estoque não pode ser negativo ou nulo");
        }

        this.estoqueAtual = novoSaldo;
    }

    public void adicionarEstoque(Integer quantidade) {
        if (quantidade == null || quantidade <= 0) {
            throw new OperacaoNaoPermitidaException(
                    "Erro: a quantidade adicionada deve ser positiva");
        }

        this.estoqueAtual += quantidade;
    }

    public void retirarEstoque(Integer quantidade) {
        if (quantidade == null || quantidade <= 0) {
            throw new OperacaoNaoPermitidaException(
                    "Erro: a quantidade retirada deve ser positiva");
        }

        if (quantidade > this.estoqueAtual) {
            throw new OperacaoNaoPermitidaException(
                    "Erro: estoque insuficiente para realizar a saída");
        }

        this.estoqueAtual -= quantidade;
    }

    public Integer getEstoqueMinimo() {
        return estoqueMinimo;
    }

    public void setEstoqueMinimo(Integer estoqueMinimo) {
        this.estoqueMinimo = estoqueMinimo;
    }

    public LocalDateTime getDataCadastro() {
        return dataCadastro;
    }

    public Boolean getAtivo() {
        return ativo;
    }

    public void setAtivo(Boolean ativo) {
        this.ativo = ativo;
    }

}
