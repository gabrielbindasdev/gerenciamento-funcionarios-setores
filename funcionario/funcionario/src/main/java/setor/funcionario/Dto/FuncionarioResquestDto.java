package setor.funcionario.Dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FuncionarioResquestDto {

    @NotBlank(message = "o nome é obrigatorio")
    private String nome;

    @NotBlank(message = "o telefone é obrigatorio")
    private String telefone;

    @NotBlank(message = "o cpf é obrigatorio")
    @Size(max = 11, min = 11, message = "o cpf deve ter 11 digitos")
    private String cpf;

    @NotNull(message = "o id do setor é obrigatorio")
    private Integer setorId;

}
