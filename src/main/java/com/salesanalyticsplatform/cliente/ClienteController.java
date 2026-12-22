
package com.salesanalyticsplatform.cliente;

import com.salesanalyticsplatform.cliente.dto.ClienteRequestDTO;
import com.salesanalyticsplatform.cliente.dto.ClienteResponseDTO;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @PostMapping("/clientes")
    public ClienteResponseDTO criar(
            @Valid @RequestBody ClienteRequestDTO dto) {

        return clienteService.salvar(dto);
    }

    @GetMapping("/clientes")
    public List<ClienteResponseDTO> listarTodos() {
        return clienteService.listarTodos();
    }

    @GetMapping("/clientes/inativos")
    public List<ClienteResponseDTO> listarInativos() {
        return clienteService.listarInativos();
    }

    @GetMapping("/clientes/{id}")
    public ClienteResponseDTO buscarPorId(@PathVariable Long id) {
        return clienteService.buscarPorId(id);
    }

    @PutMapping("/clientes/{id}")
    public ClienteResponseDTO atualizar(
            @PathVariable Long id,
            @Valid @RequestBody ClienteRequestDTO dto) {

        return clienteService.atualizar(id, dto);
    }

    @DeleteMapping("/clientes/{id}")
    public void desativar(@PathVariable Long id) {
        clienteService.desativar(id);
    }

    @PutMapping("/clientes/{id}/reativar")
    public void reativar(@PathVariable Long id) {
        clienteService.reativar(id);
    }
}
