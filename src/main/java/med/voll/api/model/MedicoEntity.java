package med.voll.api.model;

import jakarta.persistence.*;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import med.voll.api.DTO.DadosAtualizarMedicosDTO;
import med.voll.api.DTO.DadosCadastroMedicoDTO;
import med.voll.api.endereco.Endereco;
import med.voll.api.enums.Especialidade;
import med.voll.api.enums.StatusMedico;

@Table(name = "MEDICOS")
@Entity(name = "Medico")
@Getter // gera os getters
@NoArgsConstructor // gera o construtor sem nenhum argumentos que a jpa exige
@AllArgsConstructor // Construtor com todos argumentos
@EqualsAndHashCode(of = "id") //gera o equals e o hashcode apena encima do id e nao de todos atributos
public class MedicoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    @Column(unique = true, length = 100)
    private String email;
    private String telefone;
    @Column(unique = true, length = 100)
    private String crm;

    @Enumerated(EnumType.STRING)
    private Especialidade especialidade;

    @Embedded // diz que essa classe nao vai ser uma tabela a parte e sim uma coluna na tabela medicos
    private Endereco endereco;

    @Enumerated(EnumType.STRING)
    private StatusMedico stMedico;

    public MedicoEntity(DadosCadastroMedicoDTO dados) {
        this.nome = dados.nome();
        this.email = dados.email();
        this.telefone = dados.telefone();
        this.crm = dados.crm();
        this.especialidade = dados.especialidade();
        this.endereco = new Endereco(dados.endereco());

        if (dados.stMedico() != null) {
            this.stMedico = dados.stMedico();
        }
        else {
            this.stMedico = StatusMedico.ATIVO;
        }
    }


    public void atualizarInformacoes(@Valid DadosAtualizarMedicosDTO dados) { //metodo para atualizar os campos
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

    public void excluir() {
        this.stMedico = StatusMedico.INATIVO; // Aqui acontece o "Update" disfarçado
    }



}
