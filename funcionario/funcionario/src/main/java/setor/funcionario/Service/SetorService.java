package setor.funcionario.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import setor.funcionario.Dto.SetorRequestDto;
import setor.funcionario.Dto.SetorResponseDto;
import setor.funcionario.Erros.NaoEcontrado;
import setor.funcionario.entity.SetorEntity;
import setor.funcionario.repository.FuncionarioRespository;
import setor.funcionario.repository.SetorRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SetorService {

    private final FuncionarioRespository funcionarioRespository;
    private final SetorRepository setorRepository;

    public SetorResponseDto cadastrarsetor(SetorRequestDto dto){

        SetorEntity setor = SetorEntity.builder().nome(dto.getNome()).build();

        setorRepository.save(setor);

        return SetorResponseDto.builder().id(setor.getId()).nome(setor.getNome()).build();

    }

    public String deletar(Integer id){

        SetorEntity setor = setorRepository.findById(id).orElseThrow(() -> new NaoEcontrado("nenhum setor com esse id"));
        setorRepository.delete(setor);
        return "setor deletado";
    }

    public List<SetorResponseDto> mostrartodos(){
        return setorRepository.findAll().stream()
                .map(setor -> SetorResponseDto.builder().nome(setor.getNome()).id(setor.getId()).build()).toList();
    }

    public SetorResponseDto atualizar(Integer id, SetorRequestDto dto){

        SetorEntity setor = setorRepository.findById(id).orElseThrow(() -> new NaoEcontrado("esse id nao pertence a nenhum setor"));

        setor.setNome(dto.getNome());

        setorRepository.save(setor);
        return SetorResponseDto.builder().id(setor.getId()).nome(setor.getNome()).build();
    }
}
