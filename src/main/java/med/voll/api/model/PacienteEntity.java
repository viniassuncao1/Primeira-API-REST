package med.voll.api.model;


import jakarta.persistence.*;
import lombok.*;
import med.voll.api.DTO.DadosCadastroPacienteDTO;
import med.voll.api.endereco.Endereco;

@Entity(name = "pacientes")
@Table(name = "PACIENTE")
@EqualsAndHashCode( of = "id")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PacienteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_PACIENTE")
    private Long id;
    private String nome;
    private String email;
    private String cpf;
    private String telefone;

    @Embedded
    private Endereco endereco;

    public PacienteEntity(DadosCadastroPacienteDTO dados) {
        this.nome = dados.nome();
        this.email = dados.email();
        this.cpf = dados.cpf();
        this.telefone = dados.telefone();
        this.endereco =  new Endereco(dados.endereco());
    }



}
