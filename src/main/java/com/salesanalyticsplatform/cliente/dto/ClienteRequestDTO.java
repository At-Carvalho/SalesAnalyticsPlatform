package com.salesanalyticsplatform.cliente.dto;

import com.salesanalyticsplatform.validation.ValidCpfCnpj;
import jakarta.validation.constraints.*;

public record ClienteRequestDTO(

        @NotBlank(message = "Erro: o nome é obrigatório")
        @Size(max = 150, message = "Erro: o nome deve ter no máximo 150 caracteres")
        String nome,

        @NotBlank(message = "Erro: o e-mail é obrigatório")
        @Email(message = "Erro: o e-mail informado é inválido")
        @Size(max = 150, message = "Erro: o e-mail deve ter no máximo 150 caracteres")
        String email,

        @NotBlank(message = "Erro: o CPF/CNPJ é obrigatório")
        @Size(min = 11, max = 14, message = "Erro: informe um CPF com 11 dígitos ou um CNPJ com 14 dígitos")
        @Pattern(regexp = "[0-9]{11}|[0-9]{14}",
                message = "Erro: informe um CPF com 11 dígitos ou um CNPJ com 14 dígitos")
        @ValidCpfCnpj
        String cpfCnpj,

        @Size(max = 20, message = "Erro: o telefone deve ter no máximo 20 caracteres")
        String telefone,

        @Size(max = 255, message = "Erro: o endereço deve ter no máximo 255 caracteres")
        String endereco

) {}