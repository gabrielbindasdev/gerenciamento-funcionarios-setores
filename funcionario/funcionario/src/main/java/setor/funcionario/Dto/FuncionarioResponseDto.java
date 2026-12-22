package setor.funcionario.Dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;

@Getter
@Setter
@Builder
public class FuncionarioResponseDto {

    private Integer id;

    private String nome;

    private String telefone;

    private String cpf;

    private OffsetDateTime datadecadastro;

    private LocalDateTime datadeatualizacao;

    private Integer setor;
}
