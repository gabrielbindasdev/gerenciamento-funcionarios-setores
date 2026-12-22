package setor.funcionario.entity;


import jakarta.persistence.*;
import lombok.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Entity
@Table(name = "setores")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SetorEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nome;

    @OneToMany(mappedBy = "setorEntity", fetch = FetchType.LAZY)
    private List<FuncionarioEntity> funcionarios;

}
