package cl.nutrivida.repo;
import cl.nutrivida.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
public interface UsuarioRepository extends JpaRepository<Usuario,Long> { java.util.Optional<Usuario> findByCorreo(String correo); }
