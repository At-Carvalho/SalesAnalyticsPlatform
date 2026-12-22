package com.salesanalyticsplatform.cliente;

import com.salesanalyticsplatform.cliente.dto.ClienteRequestDTO;
import com.salesanalyticsplatform.cliente.dto.ClienteResponseDTO;
import org.springframework.stereotype.Component;

@Component
public class ClienteMapper {

    public Cliente toEntity(ClienteRequestDTO dto) {
        Cliente cliente = new Cliente();

        cliente.setNome(dto.nome());
        cliente.setEmail(dto.email());
        cliente.setCpfCnpj(dto.cpfCnpj());
        cliente.setTelefone(dto.telefone());
        cliente.setEndereco(dto.endereco());

        return cliente;
    }

    public ClienteResponseDTO toResponseDTO(Cliente cliente) {

        String documento = cliente.getCpfCnpj();
        String documentoMascarado;

        if (documento.length() == 11) {
            documentoMascarado = "***.***.***-" + documento.substring(9);
        } else {
            documentoMascarado = "**.***.***/****-" + documento.substring(12);
        }

        return new ClienteResponseDTO(
                cliente.getId(),
                cliente.getNome(),
                cliente.getEmail(),
                documentoMascarado,
                cliente.getTelefone(),
                cliente.getEndereco(),
                cliente.getDataCadastro(),
                cliente.getAtivo()
        );
    }
}