package med.voll.api.service;

import med.voll.api.DTO.DadosAtualizarMedicosDTO;
import med.voll.api.DTO.DadosCadastroMedicoDTO;
import med.voll.api.DTO.DadosListagemMedicoDTO;
import med.voll.api.DTO.DadosListagemMedicoEnderecoDTO;
import med.voll.api.enums.StatusMedico;
import med.voll.api.model.MedicoEntity;
import med.voll.api.repository.MedicosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MedicoService {

    @Autowired
    private MedicosRepository repository;

    @Transactional
    public void cadastrar(DadosCadastroMedicoDTO dados) {
        repository.save(new MedicoEntity(dados));
    }

    public Page<DadosListagemMedicoDTO> listarAtivos(Pageable paginacao) {
        return repository.findAllByStMedico(StatusMedico.ATIVO, paginacao)
                .map(DadosListagemMedicoDTO::new);
    }

    public Page<DadosListagemMedicoEnderecoDTO> listarComEndereco(Pageable paginacao) {
        return repository.findAllByStMedico(StatusMedico.ATIVO, paginacao)
                .map(DadosListagemMedicoEnderecoDTO::new);
    }

    @Transactional
    public void atualizar(Long id, DadosAtualizarMedicosDTO dados) {
        // Agora buscamos pelo ID que veio da URL (argumento do método)
        var medico = repository.getReferenceById(id);

        // As informações para atualizar (nome, endereço, etc) continuam vindo do DTO
        medico.atualizarInformacoes(dados);
    }

    @Transactional
    public void excluir(Long id) {
        var medico = repository.getReferenceById(id);
        medico.excluir();
    }
}