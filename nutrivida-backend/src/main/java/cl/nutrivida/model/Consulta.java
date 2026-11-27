package cl.nutrivida.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
@Entity @Table(name="consultas") public class Consulta {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 public String nombre; public String correo; @Column(length=2000) public String mensaje;
 public Consulta() {}
}
