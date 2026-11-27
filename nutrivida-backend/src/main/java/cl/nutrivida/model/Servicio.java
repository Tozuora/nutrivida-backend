package cl.nutrivida.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
@Entity @Table(name="servicios") public class Servicio {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 public String titulo; public String descripcion;
 public Servicio() {}
}
