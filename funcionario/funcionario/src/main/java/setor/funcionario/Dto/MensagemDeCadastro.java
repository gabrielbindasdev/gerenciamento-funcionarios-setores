package setor.funcionario.Dto;

import org.springframework.stereotype.Component;

@Component
public class MensagemDeCadastro {

    public String cadastrar(String funcionario){
        return "funcionario " + funcionario + " cadastrado";
    }

    public String deletar(String funcionario, String cpf){
        return "o funcionario " + funcionario + " foi deletado, cujo cpf é o " + cpf;
    }
}
