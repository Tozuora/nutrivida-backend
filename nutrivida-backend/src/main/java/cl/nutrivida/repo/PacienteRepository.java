package cl.nutrivida.repo;
import cl.nutrivida.model.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;
public interface PacienteRepository extends JpaRepository<Paciente,Long> {  }
