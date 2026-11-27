package cl.nutrivida.controller;
import cl.nutrivida.model.Paciente;
import cl.nutrivida.repo.PacienteRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
@RestController @RequestMapping("/api/pacientes") public class PacienteController {
 private final PacienteRepository repo;
 public PacienteController(PacienteRepository repo){this.repo=repo;}
 public record Payload(@NotBlank String nombre,@NotBlank @Email String correo,String telefono){}
 @GetMapping public List<Paciente> all(){return repo.findAll();}
 @GetMapping("/{id}") public Paciente one(@PathVariable Long id){return repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"No encontrado"));}
 @PostMapping public ResponseEntity<Paciente> create(@Valid @RequestBody Payload req){Paciente entity=new Paciente();entity.nombre=req.nombre(); entity.correo=req.correo(); entity.telefono=req.telefono();return ResponseEntity.status(201).body(repo.save(entity));}
 @PutMapping("/{id}") public Paciente update(@PathVariable Long id,@Valid @RequestBody Payload req){Paciente entity=one(id);entity.nombre=req.nombre(); entity.correo=req.correo(); entity.telefono=req.telefono();return repo.save(entity);}
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){if(!repo.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND,"No encontrado");repo.deleteById(id);return ResponseEntity.noContent().build();}
}
