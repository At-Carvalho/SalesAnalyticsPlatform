package com.salesanalyticsplatform.produto.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record ProdutoRequestDTO(

    @NotBlank(message = "Erro: o nome é obrigatório")
    @Size(max = 150, message = "Erro: o nome deve ter no máximo 150 caracteres")
    String nome,

    @NotBlank(message = "Erro: a descrição é obrigatória")
    @Size(max = 255, message = "Erro: a descrição deve ter no máximo 255 caracteres")
    String descricao,

    @NotBlank(message = "Erro: o código é obrigatório")
    @Size(max = 50, message = "Erro: o código deve ter no máximo 50 caracteres")
    String codigo,

    @NotNull(message = "Erro: o preço é obrigatório")
    @DecimalMin(value = "0.01", message = "Erro: o preço deve ser maior que zero")
    @Digits(integer = 8, fraction = 2, message = "Erro: o preço deve ter no máximo 8 dígitos inteiros e 2 decimais")
    BigDecimal preco,

    @NotNull(message = "Erro: o estoque mínimo é obrigatório")
    @Min(value = 0, message = "Erro: o estoque mínimo não pode ser negativo")
    Integer estoqueMinimo

) {}
