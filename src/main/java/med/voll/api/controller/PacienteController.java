package med.voll.api.controller;


import jakarta.transaction.Transactional;
import med.voll.api.DTO.DadosCadastroPacienteDTO;
import med.voll.api.DTO.DadosListagemPacienteDTO;
import med.voll.api.model.PacienteEntity;
import med.voll.api.repository.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("pacientes")
public class PacienteController {

    @Autowired
    private PacienteRepository pacienteRepository;


    @PostMapping
    @Transactional
    public void cadastrar(@RequestBody DadosCadastroPacienteDTO paciente) {
        pacienteRepository.save(new PacienteEntity(paciente));
    }

    @GetMapping("listar-pacientes")
    public Page<DadosListagemPacienteDTO> listarpacientes(Pageable paginacao) {
        return pacienteRepository.findAll(paginacao)
                .map(DadosListagemPacienteDTO::new);
    }
}
