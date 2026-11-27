package cl.nutrivida.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
@Entity @Table(name="pacientes") public class Paciente {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 public String nombre; public String correo; public String telefono;
 public Paciente() {}
}
