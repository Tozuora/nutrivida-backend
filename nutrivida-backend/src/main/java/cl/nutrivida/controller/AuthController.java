package cl.nutrivida.controller;
import cl.nutrivida.repo.UsuarioRepository;
import cl.nutrivida.security.JwtService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.http.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestController @RequestMapping("/api/auth") public class AuthController {
 private final UsuarioRepository users;private final PasswordEncoder encoder;private final JwtService jwt;
 public AuthController(UsuarioRepository users,PasswordEncoder encoder,JwtService jwt){this.users=users;this.encoder=encoder;this.jwt=jwt;}
 public record LoginRequest(@Email @NotBlank String correo,@NotBlank String contrasena){}
 @PostMapping("/login") public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request){
  var user=users.findByCorreo(request.correo().trim().toLowerCase());
  if(user.isEmpty()||!encoder.matches(request.contrasena(),user.get().claveHash))return ResponseEntity.status(401).body(Map.of("error","Credenciales incorrectas"));
  var u=user.get();return ResponseEntity.ok(Map.of("token",jwt.create(u.correo,u.rol),"correo",u.correo,"rol",u.rol,"expiresInMs",jwt.getExpiration()));
 }
 @GetMapping("/me") public Map<String,String> me(Authentication auth){return Map.of("correo",auth.getName(),"rol",auth.getAuthorities().stream().findFirst().orElseThrow().getAuthority().replace("ROLE_",""));}
}
