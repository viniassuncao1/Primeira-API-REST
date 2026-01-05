package med.voll.api.DTO;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DadosAtualizarMedicosDTO(
        @NotNull
        Long id,
        String nome,
        String telefone,
        @Valid
        DadosEnderecoDTO endereco
) {}
