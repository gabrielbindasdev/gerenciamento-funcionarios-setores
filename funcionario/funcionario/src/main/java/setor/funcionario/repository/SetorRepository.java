package setor.funcionario.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import setor.funcionario.entity.SetorEntity;

import java.util.List;

public interface SetorRepository extends JpaRepository<SetorEntity, Integer> {
    List<SetorEntity> id(Integer id);
}
