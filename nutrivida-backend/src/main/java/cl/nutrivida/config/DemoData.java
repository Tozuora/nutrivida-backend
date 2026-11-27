package cl.nutrivida.config;
import cl.nutrivida.model.*;
import cl.nutrivida.repo.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.*;
import org.springframework.security.crypto.password.PasswordEncoder;
@Configuration public class DemoData {
 @Bean CommandLineRunner init(UsuarioRepository users, ServicioRepository services, PasswordEncoder encoder,
 @Value("${app.demo.admin-email}") String adminMail,@Value("${app.demo.admin-password}") String adminPassword,
 @Value("${app.demo.user-email}") String userMail,@Value("${app.demo.user-password}") String userPassword){return args->{
  seed(users,encoder,adminMail,adminPassword,"ADMIN");seed(users,encoder,userMail,userPassword,"USER");
  if(services.count()==0){add(services,"Evaluación nutricional","Conoce tu estado nutricional mediante una evaluación personalizada.");add(services,"Planes alimenticios","Recibe orientación alimentaria adaptada a tus necesidades.");add(services,"Seguimiento nutricional","Realiza un seguimiento de tus avances y objetivos nutricionales.");}
 };}
 private void seed(UsuarioRepository repo,PasswordEncoder encoder,String mail,String pass,String role){if(pass==null||pass.isBlank())return;String normalized=mail.trim().toLowerCase();if(repo.findByCorreo(normalized).isEmpty()){Usuario u=new Usuario();u.correo=normalized;u.claveHash=encoder.encode(pass);u.rol=role;repo.save(u);}}
 private void add(ServicioRepository repo,String name,String desc){Servicio s=new Servicio();s.titulo=name;s.descripcion=desc;repo.save(s);}
}
