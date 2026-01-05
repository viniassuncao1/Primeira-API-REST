package med.voll.api.DTO;

import med.voll.api.enums.Especialidade;
import med.voll.api.model.MedicoEntity;

public record DadosListagemMedicoEnderecoDTO(
        // Estes são os campos que o Front-end vai receber (o JSON final)
        Long id,
        String nome,
        String email,
        String crm,
        Especialidade especialidade,
        DadosEnderecoDTO endereco) {

    // Construtor Personalizado: Ele ensina o DTO a "sugar" os dados de uma Entidade
    public DadosListagemMedicoEnderecoDTO(MedicoEntity medico) {
        // O 'this' chama o construtor padrão do Record lá de cima.
        // Estamos dizendo: "Preencha meus campos (nome, email...) pegando os valores de dentro desse médico (Entidade)"
        this(
                medico.getId(),
                medico.getNome(),
                medico.getEmail(),
                medico.getCrm(),
                medico.getEspecialidade(),
                new DadosEnderecoDTO(medico.getEndereco()));
    }
}

