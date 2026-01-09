package med.voll.api.model;


import jakarta.persistence.*;
import jakarta.validation.Valid;
import lombok.*;
import med.voll.api.DTO.DadosAtualizarPacienteDTO;
import med.voll.api.DTO.DadosCadastroPacienteDTO;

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
    private EnderecoEntity endereco;

    public PacienteEntity(DadosCadastroPacienteDTO dados) {
        this.nome = dados.nome();
        this.email = dados.email();
        this.cpf = dados.cpf();
        this.telefone = dados.telefone();
        this.endereco =  new EnderecoEntity(dados.endereco());
    }

    public void atualizarInformacoes(@Valid DadosAtualizarPacienteDTO dados) { //metodo para atualizar os campos
        if (dados.nome() != null) { //verifica se o campo é diferente de null antes de sobreescrever
            this.nome = dados.nome();
        }
        if (dados.telefone() != null) {
            this.telefone = dados.telefone();
        }
        if (dados.endereco() != null) {
            this.endereco.atualizarInformacoes(dados.endereco()); // utiliza a funcao do proprio endereco para verificar os campos e sobreescrever
        }

    }



}
