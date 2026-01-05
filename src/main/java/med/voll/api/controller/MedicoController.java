package med.voll.api.controller;

import jakarta.validation.Valid;
import med.voll.api.DTO.DadosAtualizarMedicosDTO;
import med.voll.api.DTO.DadosCadastroMedicoDTO;
import med.voll.api.DTO.DadosListagemMedicoDTO;
import med.voll.api.DTO.DadosListagemMedicoEnderecoDTO;
import med.voll.api.service.MedicoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/medicos")
public class MedicoController {

    @Autowired
    private MedicoService service; // Injetamos o Service, não mais o Repository

    @PostMapping
    public ResponseEntity<Void> cadastrarMedico(@RequestBody @Valid DadosCadastroMedicoDTO dados) {
        service.cadastrar(dados);
        // Retorna 204 (Created geralmente pede URI, mas 204 serve se não retornar nada)
        // ou 201 se você mudar o service para retornar o ID.
        // Por hora, mantendo simples:
        return ResponseEntity.noContent().build();
    }

    @GetMapping("listar-medicos")
    public ResponseEntity<Page<DadosListagemMedicoDTO>> listarMedico(@PageableDefault(size = 10, page = 0, sort = "nome") Pageable paginacao) {
        var page = service.listarAtivos(paginacao);
        return ResponseEntity.ok(page);
    }

    @GetMapping("listar-medicos-endereco")
    public ResponseEntity<Page<DadosListagemMedicoEnderecoDTO>> listarMedicosEndereco(Pageable paginacao) {
        var page = service.listarComEndereco(paginacao);
        return ResponseEntity.ok(page);
    }

    @PutMapping("atualizar-medicos/{id}")
    public ResponseEntity<Void> atualizar(@PathVariable Long id, @RequestBody @Valid DadosAtualizarMedicosDTO dados) {
        // Você precisaria garantir que o DTO não precise carregar o ID,
        // ou setar o ID no service manualmente.
        service.atualizar(id, dados);
        return ResponseEntity.noContent().build();
    }
    

    @DeleteMapping("deletar-medico/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }
}