package setor.funcionario.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import setor.funcionario.Dto.FuncionarioResponseDto;
import setor.funcionario.entity.FuncionarioEntity;

import java.util.List;
import java.util.Optional;

public interface FuncionarioRespository extends JpaRepository<FuncionarioEntity, Integer> {
    List<FuncionarioEntity> id(Integer id);

    Optional<FuncionarioEntity> findByCpf(String cpf);

    @EntityGraph(attributePaths = "setorEntity")
    List<FuncionarioEntity> findAll();

    List<FuncionarioEntity> findByNome(String nome);


}
