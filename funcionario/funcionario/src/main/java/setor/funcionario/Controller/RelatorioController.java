package setor.funcionario.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import setor.funcionario.Dto.RelatorioDto;
import setor.funcionario.Service.RelatorioService;

@RestController
@RequestMapping("/relatorio")
@RequiredArgsConstructor
@Tag(name = "Relatórios")
public class RelatorioController {

    private final RelatorioService relatorioService;

    @Operation(summary = "Gera relatório de funcionários e setores")
    @ApiResponse(responseCode = "200", description = "Relatório gerado com sucesso")
    @GetMapping
    public RelatorioDto relatorio() {
        return relatorioService.relatorio();
    }
}
