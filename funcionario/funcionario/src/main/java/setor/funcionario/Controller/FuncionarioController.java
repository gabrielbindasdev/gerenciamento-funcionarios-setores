package setor.funcionario.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;
import setor.funcionario.Dto.FuncionarioResponseDto;
import setor.funcionario.Dto.FuncionarioResquestDto;
import setor.funcionario.Service.FuncionarioService;

import java.util.List;

@RestController
@RequestMapping("/funcionario")
@RequiredArgsConstructor
@Tag(name = "Funcionários", description = "Gerenciamento de funcionários")
public class FuncionarioController {

    private final FuncionarioService funcionarioService;

    @Operation(summary = "Lista todos os funcionários")
    @ApiResponse(responseCode = "200", description = "Funcionários encontrados")
    @GetMapping
    public List<FuncionarioResponseDto> mostrartodos() {
        return funcionarioService.mostratodos();
    }

    @Operation(summary = "Cadastra um funcionário")
    @ApiResponse(responseCode = "200", description = "Funcionário cadastrado com sucesso")
    @ApiResponse(responseCode = "400", description = "Dados inválidos")
    @PostMapping
    public FuncionarioResponseDto cadastrarfuncionario(
            @Valid @RequestBody FuncionarioResquestDto dto) {
        return funcionarioService.cadastrar(dto);
    }

    @Operation(summary = "Exclui um funcionário pelo ID")
    @ApiResponse(responseCode = "200", description = "Funcionário excluído")
    @ApiResponse(responseCode = "404", description = "Funcionário não encontrado")
    @DeleteMapping("/{id}")
    public String deletarfuncionario(@PathVariable Integer id) {
        return funcionarioService.deletar(id);
    }

    @Operation(summary = "Atualiza um funcionário pelo ID")
    @ApiResponse(responseCode = "200", description = "Funcionário atualizado")
    @ApiResponse(responseCode = "400", description = "Dados inválidos")
    @ApiResponse(responseCode = "404", description = "Funcionário ou setor não encontrado")
    @PutMapping("/{id}")
    public FuncionarioResponseDto atualizar(
            @PathVariable Integer id,
            @Valid @RequestBody FuncionarioResquestDto dto) {
        return funcionarioService.atualizar(id, dto);
    }

    @Operation(summary = "Busca um funcionário pelo CPF")
    @ApiResponse(responseCode = "200", description = "Funcionário encontrado")
    @ApiResponse(responseCode = "404", description = "Funcionário não encontrado")
    @GetMapping("/buscarpelocpf/{cpf}")
    public FuncionarioResponseDto buscarpelocpf(@PathVariable String cpf) {
        return funcionarioService.buscarporcpf(cpf);
    }

    @Operation(summary = "Lista funcionários com paginação")
    @ApiResponse(responseCode = "200", description = "Página de funcionários retornada")
    @GetMapping("/page")
    public Page<FuncionarioResponseDto> buscarporpage(Pageable pageable) {
        return funcionarioService.page(pageable);
    }

    @Operation(summary = "Busca um funcionário pelo nome")
    @ApiResponse(responseCode = "200", description = "Funcionário encontrado")
    @ApiResponse(responseCode = "404", description = "Funcionário não encontrado")
    @GetMapping("/buscarpelonome/{nome}")
    public List<FuncionarioResponseDto> buscarpelonome(@PathVariable String nome) {
        return funcionarioService.buscarpelonome(nome);
    }
}
