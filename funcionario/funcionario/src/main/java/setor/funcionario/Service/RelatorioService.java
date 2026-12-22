package setor.funcionario.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import setor.funcionario.Dto.RelatorioDto;
import setor.funcionario.repository.FuncionarioRespository;
import setor.funcionario.repository.SetorRepository;

@Service
@RequiredArgsConstructor
public class RelatorioService {

    private final FuncionarioRespository funcionarioRespository;
    private final SetorRepository setorRepository;


    public RelatorioDto relatorio(){

        long numerodefuncionarios = funcionarioRespository.count();
        long numerodesetores = setorRepository.count();

        return new RelatorioDto(numerodefuncionarios, numerodesetores);
    }
}
