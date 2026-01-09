package med.voll.api.controller;


import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import med.voll.api.DTO.*;
import med.voll.api.model.PacienteEntity;
import med.voll.api.repository.PacienteRepository;
import med.voll.api.service.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("pacientes")
public class PacienteController {

    @Autowired
    private PacienteService  pacienteService;


    @PostMapping
    public ResponseEntity<Void> cadastrarMedico(@RequestBody @Valid DadosCadastroPacienteDTO dados) {
        pacienteService.cadastrar(dados);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("listar-pacientes")
    public ResponseEntity<Page<DadosListagemPacienteDTO>> listarpacientes(@PageableDefault(size = 10, page = 0, sort = "nome") Pageable paginacao) {
        var page = pacienteService.listarPaciente(paginacao);
        return ResponseEntity.ok(page);
    }

    @PutMapping("atualizar-paciente/{id}")
    public ResponseEntity<Void> atualizar(@PathVariable Long id, @RequestBody @Valid DadosAtualizarPacienteDTO dados) {
        pacienteService.atualizar(id, dados);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("deletar-paciente/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        pacienteService.excluir(id);
        return ResponseEntity.noContent().build();
    }


}
