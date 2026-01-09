package med.voll.api.DTO;

import med.voll.api.model.PacienteEntity;

public record DadosListagemPacienteDTO(
        Long id,
        String nome,
        String telefone
) {
    // Construtor Personalizado: Ele ensina o DTO a "sugar" os dados de uma Entidade
    public DadosListagemPacienteDTO(PacienteEntity paciente) {
        // O 'this' chama o construtor padrão do Record lá de cima.
        // Estamos dizendo: "Preencha meus campos (nome, email...) pegando os valores de dentro desse médico (Entidade)"
        this(paciente.getId() ,paciente.getNome(), paciente.getTelefone());
    }
}

