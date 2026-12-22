package setor.funcionario.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;

@Entity
@Table(name = "funcionario")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FuncionarioEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nome;

    @Column(unique = true)
    private String telefone;

    @Column(unique = true)
    private String cpf;

    public OffsetDateTime datadecadastro;

    @PrePersist
    public void data(){
        if (datadecadastro == null){
            datadecadastro = OffsetDateTime.now();
        }
    }

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_funcionario_setor")
    private SetorEntity setorEntity;

    @UpdateTimestamp
    public LocalDateTime datadeatualizacao;



}
