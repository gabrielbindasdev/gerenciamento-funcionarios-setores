package setor.funcionario.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import setor.funcionario.Dto.FuncionarioResponseDto;
import setor.funcionario.Dto.FuncionarioResquestDto;
import setor.funcionario.Dto.MensagemDeCadastro;
import setor.funcionario.Erros.NaoEcontrado;
import setor.funcionario.entity.FuncionarioEntity;
import setor.funcionario.entity.SetorEntity;
import setor.funcionario.repository.FuncionarioRespository;
import setor.funcionario.repository.SetorRepository;

import java.time.OffsetDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FuncionarioService {

    private final FuncionarioRespository funcionarioRespository;
    private final SetorRepository setorRepository;
    private final MensagemDeCadastro mensagemDeCadastro;

    public FuncionarioResponseDto cadastrar(FuncionarioResquestDto dto){


        SetorEntity setor = setorRepository.findById(dto.getSetorId()).orElseThrow(() -> new NaoEcontrado("esse id de setor nao existe"));


        FuncionarioEntity funcionario = FuncionarioEntity.builder().nome(dto.getNome()).telefone(dto.getTelefone())
                .cpf(dto.getCpf()).setorEntity(setor).build();

        funcionarioRespository.save(funcionario);

        System.out.println(funcionario.getSetorEntity().getNome());

        return FuncionarioResponseDto.builder()
                .id(funcionario.getId())
                .nome(funcionario.getNome())
                .telefone(funcionario.getTelefone())
                .cpf(funcionario.getCpf())
                .datadecadastro(OffsetDateTime.now())
                .setor(dto.getSetorId())
                .build();

    }

    public String deletar(Integer id){

        FuncionarioEntity funcionario = funcionarioRespository.findById(id).orElseThrow(() -> new NaoEcontrado("esse id de funcaionario nao existe"));
        funcionarioRespository.delete(funcionario);
        return mensagemDeCadastro.deletar(funcionario.getNome(), funcionario.getCpf());

    }

    public List<FuncionarioResponseDto> mostratodos(){
        return funcionarioRespository.findAll().stream()
                .map(funcionarios ->
                        FuncionarioResponseDto.builder().id(funcionarios.getId()).nome(funcionarios.getNome())
                                .telefone(funcionarios.getTelefone()).cpf(funcionarios.getCpf()).setor(funcionarios.getSetorEntity().getId()).build()).toList();
    }

    public FuncionarioResponseDto atualizar(Integer id,FuncionarioResquestDto dto){

        FuncionarioEntity funcionario = funcionarioRespository.findById(id).orElseThrow(() -> new NaoEcontrado("nenhum funcionairo com esse id"));

        SetorEntity setor = setorRepository.findById(dto.getSetorId()).orElseThrow(() -> new NaoEcontrado("nenhum setor com esse id"));

        funcionario.setNome(dto.getNome());
        funcionario.setTelefone(dto.getTelefone());
        funcionario.setCpf(dto.getCpf());
        funcionario.setSetorEntity(setor);

        funcionarioRespository.save(funcionario);

        return FuncionarioResponseDto.builder().id(funcionario.getId())
                .nome(funcionario.getNome()).telefone(funcionario.getTelefone()).cpf(funcionario.getCpf()).setor(funcionario.getSetorEntity().getId()).build();

    }

    public FuncionarioResponseDto buscarporcpf(String cpf){

        FuncionarioEntity funcionario = funcionarioRespository.findByCpf(cpf).orElseThrow(() -> new NaoEcontrado("nenhum funcionario cadastrado com esse cpf"));

        return FuncionarioResponseDto.builder().id(funcionario.getId()).nome(funcionario.getNome())
                .telefone(funcionario.getTelefone())
                .setor(funcionario.getSetorEntity().getId()).build();
    }

    public Page<FuncionarioResponseDto> page(Pageable pageable){

        return funcionarioRespository.findAll(pageable)
                .map(funcionario -> FuncionarioResponseDto.builder()
                        .id(funcionario.getId())
                        .nome(funcionario.getNome())
                        .telefone(funcionario.getTelefone())
                        .cpf(funcionario.getCpf())
                        .setor(funcionario.getSetorEntity().getId())
                        .build());
    }

    public List<FuncionarioResponseDto> buscarpelonome(String nome){

        List<FuncionarioEntity> funcionario = funcionarioRespository.findByNome(nome);

        if (funcionario.isEmpty()){
            throw  new NaoEcontrado("nenhum funcionario com esse nome");
        }

        return funcionario.stream()
                .map(funcionarios -> FuncionarioResponseDto.builder()
                        .id(funcionarios.getId())
                        .nome(funcionarios.getNome())
                        .telefone(funcionarios.getTelefone())
                        .cpf(funcionarios.getCpf())
                        .setor(funcionarios.getSetorEntity().getId())
                        .datadecadastro(funcionarios.getDatadecadastro())
                        .datadeatualizacao(funcionarios.getDatadeatualizacao())
                        .build())
                .toList();
    }
}










