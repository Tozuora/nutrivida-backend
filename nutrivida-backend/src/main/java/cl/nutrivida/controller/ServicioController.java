package cl.nutrivida.controller;
import cl.nutrivida.model.Servicio;
import cl.nutrivida.repo.ServicioRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
@RestController @RequestMapping("/api/servicios") public class ServicioController {
 private final ServicioRepository repo;
 public ServicioController(ServicioRepository repo){this.repo=repo;}
 public record Payload(@NotBlank String titulo,@NotBlank String descripcion){}
 @GetMapping public List<Servicio> all(){return repo.findAll();}
 @GetMapping("/{id}") public Servicio one(@PathVariable Long id){return repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"No encontrado"));}
 @PostMapping public ResponseEntity<Servicio> create(@Valid @RequestBody Payload req){Servicio entity=new Servicio();entity.titulo=req.titulo(); entity.descripcion=req.descripcion();return ResponseEntity.status(201).body(repo.save(entity));}
 @PutMapping("/{id}") public Servicio update(@PathVariable Long id,@Valid @RequestBody Payload req){Servicio entity=one(id);entity.titulo=req.titulo(); entity.descripcion=req.descripcion();return repo.save(entity);}
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){if(!repo.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND,"No encontrado");repo.deleteById(id);return ResponseEntity.noContent().build();}
}
