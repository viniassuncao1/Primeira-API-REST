package med.voll.api.repository;

import med.voll.api.model.MedicoEntity;
import med.voll.api.enums.StatusMedico;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedicosRepository extends JpaRepository<MedicoEntity, Long> { //extende da jparepository passando primeiro o tipo da entidade e o tipo da PK

    // O Spring monta o select automaticamente:
    // SELECT * FROM medicos WHERE st_medico = ?
    Page<MedicoEntity> findAllByStMedico(StatusMedico status, Pageable paginacao); // metodo para mostrar apenas os medicos ativos
}
