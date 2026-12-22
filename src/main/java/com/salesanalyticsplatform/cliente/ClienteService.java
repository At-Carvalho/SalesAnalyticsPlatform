
package com.salesanalyticsplatform.cliente;

import org.springframework.stereotype.Service;
import java.util.List;
import com.salesanalyticsplatform.cliente.dto.ClienteRequestDTO;
import com.salesanalyticsplatform.cliente.dto.ClienteResponseDTO;
import com.salesanalyticsplatform.exception.*;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;
    private final ClienteMapper clienteMapper;

    public ClienteService(
            ClienteRepository clienteRepository,
            ClienteMapper clienteMapper) {

        this.clienteRepository = clienteRepository;
        this.clienteMapper = clienteMapper;
    }

    public ClienteResponseDTO salvar(ClienteRequestDTO dto) {

        if (clienteRepository.existsByEmail(dto.email())) {
            throw new RecursoDuplicadoException(
                    "Erro: este e-mail já está cadastrado");
        }

        if (clienteRepository.existsByCpfCnpj(dto.cpfCnpj())) {
            throw new RecursoDuplicadoException(
                    "Erro: este CPF/CNPJ já está cadastrado");
        }

        Cliente cliente = clienteMapper.toEntity(dto);

        Cliente clienteSalvo = clienteRepository.save(cliente);

        return clienteMapper.toResponseDTO(clienteSalvo);
    }

    public List<ClienteResponseDTO> listarTodos() {

        return clienteRepository.findByAtivoTrue()
                .stream()
                .map(clienteMapper::toResponseDTO)
                .toList();
    }

    public List<ClienteResponseDTO> listarInativos() {

        return clienteRepository.findByAtivoFalse()
                .stream()
                .map(clienteMapper::toResponseDTO)
                .toList();
    }

    public ClienteResponseDTO buscarPorId(Long id) {

        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "Erro: o cliente não foi encontrado"));

        return clienteMapper.toResponseDTO(cliente);
    }

    public ClienteResponseDTO atualizar(
            Long id, ClienteRequestDTO dto) {

        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "Erro: o cliente não foi encontrado"));

        if (!cliente.getAtivo()) {
            throw new OperacaoNaoPermitidaException(
                    "Erro: não é possível atualizar um cliente inativo");
        }

        if (clienteRepository.existsByEmailAndIdNot(dto.email(), id)) {
            throw new RecursoDuplicadoException(
                    "Erro: este e-mail já pertence a outro cliente");
        }

        if (clienteRepository.existsByCpfCnpjAndIdNot(dto.cpfCnpj(), id)) {
            throw new RecursoDuplicadoException(
                    "Erro: este CPF/CNPJ já pertence a outro cliente");
        }

        cliente.setNome(dto.nome());
        cliente.setEmail(dto.email());
        cliente.setCpfCnpj(dto.cpfCnpj());
        cliente.setTelefone(dto.telefone());
        cliente.setEndereco(dto.endereco());

        Cliente clienteAtualizado = clienteRepository.save(cliente);

        return clienteMapper.toResponseDTO(clienteAtualizado);
    }

    public void desativar(Long id) {

        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "Erro: o cliente não foi encontrado"));

        if (!cliente.getAtivo()) {
            throw new OperacaoNaoPermitidaException(
                    "Erro: não é possível desativar um cliente inativo");
        }

        cliente.setAtivo(false);
        clienteRepository.save(cliente);
    }

    public void reativar(Long id) {

        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "Erro: o cliente não foi encontrado"));

        if (cliente.getAtivo()) {
            throw new OperacaoNaoPermitidaException(
                    "Erro: não é possível reativar um cliente que já está ativo");
        }

        cliente.setAtivo(true);
        clienteRepository.save(cliente);
    }
}
