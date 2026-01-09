package med.voll.api.service;

import jakarta.transaction.Transactional;
import med.voll.api.DTO.*;
import med.voll.api.enums.StatusMedico;
import med.voll.api.model.PacienteEntity;
import med.voll.api.repository.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class PacienteService {

    @Autowired
    private PacienteRepository pacienteRepository;

    @Transactional
    public void cadastrar(DadosCadastroPacienteDTO dados) {
        pacienteRepository.save(new PacienteEntity(dados));
    }

    public Page<DadosListagemPacienteDTO> listarPaciente(Pageable paginacao) {
        return pacienteRepository.findAll( paginacao)
                .map(DadosListagemPacienteDTO::new);
    }

    @Transactional
    public void atualizar(Long id, DadosAtualizarPacienteDTO dados) {
        var paciente = pacienteRepository.getReferenceById(id);
        paciente.atualizarInformacoes(dados);
    }


    public void excluir(Long id) {
        pacienteRepository.deleteById(id);
    }
}
