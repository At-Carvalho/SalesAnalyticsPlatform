
package com.salesanalyticsplatform.produto;

import com.salesanalyticsplatform.produto.dto.ProdutoRequestDTO;
import com.salesanalyticsplatform.produto.dto.ProdutoResponseDTO;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
public class ProdutoController {

    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @PostMapping("/produtos")
    public ProdutoResponseDTO criar(
            @Valid @RequestBody ProdutoRequestDTO dto) {

        return produtoService.salvar(dto);
    }

    @GetMapping("/produtos")
    public List<ProdutoResponseDTO> listarTodos() {
        return produtoService.listarTodos();
    }

    @GetMapping("/produtos/inativos")
    public List<ProdutoResponseDTO> listarInativos() {
        return produtoService.listarInativos();
    }

    @GetMapping("/produtos/{id}")
    public ProdutoResponseDTO buscarPorId(@PathVariable Long id) {
        return produtoService.buscarPorId(id);
    }

    @PutMapping("/produtos/{id}")
    public ProdutoResponseDTO atualizar(
            @PathVariable Long id,
            @Valid @RequestBody ProdutoRequestDTO dto) {

        return produtoService.atualizar(id, dto);
    }

    @DeleteMapping("/produtos/{id}")
    public void desativar(@PathVariable Long id) {
        produtoService.desativar(id);
    }

    @PutMapping("/produtos/{id}/reativar")
    public void reativar(@PathVariable Long id) {
        produtoService.reativar(id);
    }
}
