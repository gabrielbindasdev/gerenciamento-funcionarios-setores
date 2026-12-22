package setor.funcionario.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import setor.funcionario.Dto.SetorRequestDto;
import setor.funcionario.Dto.SetorResponseDto;
import setor.funcionario.Service.SetorService;

import java.util.List;

@RestController
@RequestMapping("/setor")
@RequiredArgsConstructor
@Tag(name = "Setores", description = "Gerenciamento de setores")
public class SetorController {

    private final SetorService setorService;

    @Operation(summary = "Cadastra um novo setor")
    @ApiResponse(responseCode = "200", description = "Setor cadastrado com sucesso")
    @ApiResponse(responseCode = "400", description = "Dados inválidos")
    @PostMapping
    public SetorResponseDto cadastrarsetor(
            @Valid @RequestBody SetorRequestDto dto) {
        return setorService.cadastrarsetor(dto);
    }

    @Operation(summary = "Lista todos os setores")
    @ApiResponse(responseCode = "200", description = "Lista de setores retornada")
    @GetMapping
    public List<SetorResponseDto> mostrartodos() {
        return setorService.mostrartodos();
    }

    @Operation(summary = "Exclui um setor pelo ID")
    @ApiResponse(responseCode = "200", description = "Setor excluído com sucesso")
    @ApiResponse(responseCode = "404", description = "Setor não encontrado")
    @DeleteMapping("/{id}")
    public String excluir(@PathVariable Integer id) {
        setorService.deletar(id);
        return "Setor deletado com o ID " + id;
    }

    @Operation(summary = "Atualiza parcialmente um setor pelo ID")
    @ApiResponse(responseCode = "200", description = "Setor atualizado com sucesso")
    @ApiResponse(responseCode = "400", description = "Dados inválidos")
    @ApiResponse(responseCode = "404", description = "Setor não encontrado")
    @PatchMapping("/{id}")
    public SetorResponseDto atualizar(
            @PathVariable Integer id,
            @Valid @RequestBody SetorRequestDto dto) {
        return setorService.atualizar(id, dto);
    }
}
