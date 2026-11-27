package cl.nutrivida.controller;
import cl.nutrivida.model.Consulta;
import cl.nutrivida.repo.ConsultaRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
@RestController @RequestMapping("/api/consultas") public class ConsultaController {
 private final ConsultaRepository repo;
 public ConsultaController(ConsultaRepository repo){this.repo=repo;}
 public record Payload(@NotBlank String nombre,@NotBlank @Email String correo,@NotBlank String mensaje){}
 @GetMapping public List<Consulta> all(){return repo.findAll();}
 @GetMapping("/{id}") public Consulta one(@PathVariable Long id){return repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"No encontrado"));}
 @PostMapping public ResponseEntity<Consulta> create(@Valid @RequestBody Payload req){Consulta entity=new Consulta();entity.nombre=req.nombre(); entity.correo=req.correo(); entity.mensaje=req.mensaje(); return ResponseEntity.status(201).body(repo.save(entity));}
 @PutMapping("/{id}") public Consulta update(@PathVariable Long id,@Valid @RequestBody Payload req){Consulta entity=one(id);entity.nombre=req.nombre(); entity.correo=req.correo(); entity.mensaje=req.mensaje();return repo.save(entity);}
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){if(!repo.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND,"No encontrado");repo.deleteById(id);return ResponseEntity.noContent().build();}
}
