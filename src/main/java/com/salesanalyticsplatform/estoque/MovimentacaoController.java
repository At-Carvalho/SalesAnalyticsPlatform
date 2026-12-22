
package com.salesanalyticsplatform.estoque;

import com.salesanalyticsplatform.estoque.dto.MovimentacaoRequestDTO;
import com.salesanalyticsplatform.estoque.dto.MovimentacaoResponseDTO;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movimentacoes")
public class MovimentacaoController {

    private final MovimentacaoService movimentacaoService;

    public MovimentacaoController(
            MovimentacaoService movimentacaoService) {

        this.movimentacaoService = movimentacaoService;
    }

    @PostMapping
    public MovimentacaoResponseDTO registrar(
            @Valid @RequestBody MovimentacaoRequestDTO dto) {

        return movimentacaoService.registrar(dto);
    }

    @GetMapping
    public List<MovimentacaoResponseDTO> listarTodas() {

        return movimentacaoService.listarTodas();
    }

    @GetMapping("/produtos/{produtoId}")
    public List<MovimentacaoResponseDTO> listarPorProduto(
            @PathVariable Long produtoId) {

        return movimentacaoService.listarPorProduto(produtoId);
    }

    @GetMapping("/produtos/{produtoId}/{tipo}")
    public List<MovimentacaoResponseDTO> listarPorProdutoETipo(
            @PathVariable Long produtoId,
            @PathVariable TipoMovimentacao tipo) {

        return movimentacaoService.listarPorProdutoETipo(
                produtoId, tipo);
    }
}
