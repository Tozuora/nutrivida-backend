package cl.nutrivida.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
@Entity @Table(name="usuarios") public class Usuario {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @Column(unique=true,nullable=false) public String correo; @com.fasterxml.jackson.annotation.JsonIgnore public String claveHash; public String rol;
 public Usuario() {}
}
