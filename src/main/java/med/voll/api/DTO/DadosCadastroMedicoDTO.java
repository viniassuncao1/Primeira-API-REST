package med.voll.api.DTO;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import med.voll.api.enums.Especialidade;
import med.voll.api.enums.StatusMedico;


// RECORD classe imutavel onde o java ja cria os atributo contrutor e geters e seters
public record DadosCadastroMedicoDTO(
        @NotBlank //Proibe enviar campo null e tambem vazio
        String nome,
        @NotBlank
        @Email //verifica se ta no formato email
        String email,
        @NotBlank
        String telefone,
        @NotBlank
        @Pattern(regexp = "\\d{4,6}") //expressao regular para limitar digitos entre 4 e 7 caracteres
        String crm,
        @NotNull
        Especialidade especialidade,
        @NotNull
        @Valid //valida as anotacoes do dadosendereco se sao todos validos
        DadosEnderecoDTO endereco,
        StatusMedico stMedico) {


}
