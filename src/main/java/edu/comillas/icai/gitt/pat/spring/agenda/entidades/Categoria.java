package edu.comillas.icai.gitt.pat.spring.agenda.entidades;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "categoria")
public class Categoria {

    public Categoria(){}

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id ;

    @Column(nullable = false)
    @NotBlank
    public String nombre;

    @ManyToOne
    @JoinColumn(name="user_id",referencedColumnName = "id")
    public Usuario usuario;

    public Categoria(String nombre, Usuario usuario){
        this.nombre=nombre;
        this.usuario=usuario;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
}
