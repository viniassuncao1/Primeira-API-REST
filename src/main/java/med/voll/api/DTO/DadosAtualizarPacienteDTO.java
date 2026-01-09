package med.voll.api.DTO;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record DadosAtualizarPacienteDTO(
        @NotNull
        Long id,
        String nome,
        String telefone,
        @Valid
        DadosEnderecoDTO endereco) {
}
