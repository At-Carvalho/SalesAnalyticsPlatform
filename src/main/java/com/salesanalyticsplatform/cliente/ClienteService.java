package com.salesanalyticsplatform.cliente;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public Cliente salvar(Cliente cliente) {

        if (clienteRepository.existsByEmail(cliente.getEmail())) {
            throw new RuntimeException("Erro: este e-mail já está cadastrado");
        }

        if (clienteRepository.existsByCpfCnpj(cliente.getCpfCnpj())) {
            throw new RuntimeException("Erro: este CPF/CNPJ já está cadastrado");
        }

        return clienteRepository.save(cliente);
    }

    public List<Cliente> listarTodos() {
        return clienteRepository.findAll();
    }

    public Optional<Cliente> buscarPorId(Long id) {
        return clienteRepository.findById(id);
    }

    public Cliente atualizar(Long id, Cliente dadosAtualizados) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Erro: o cliente não foi encontrado"));

        if (!cliente.getAtivo()) {
            throw new RuntimeException("Erro: não é possível atualizar um cliente inativo");
        }

        if (clienteRepository.existsByEmailAndIdNot(dadosAtualizados.getEmail(), id)) {
            throw new RuntimeException("Erro: este e-mail já pertence a outro cliente");
        }

        if (clienteRepository.existsByCpfCnpjAndIdNot(dadosAtualizados.getCpfCnpj(), id)) {
            throw new RuntimeException("Erro: este CPF/CNPJ já pertence a outro cliente");
        }

        cliente.setNome(dadosAtualizados.getNome());
        cliente.setEmail(dadosAtualizados.getEmail());
        cliente.setCpfCnpj(dadosAtualizados.getCpfCnpj());
        cliente.setTelefone(dadosAtualizados.getTelefone());
        cliente.setEndereco(dadosAtualizados.getEndereco());

        return clienteRepository.save(cliente);
    }

    public void desativar(Long id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Erro: o cliente não foi encontrado"));

        if (!cliente.getAtivo()) {
            throw new RuntimeException("Erro: não é possível desativar um cliente inativo");
        }

        cliente.setAtivo(false);

        clienteRepository.save(cliente);
    }

}