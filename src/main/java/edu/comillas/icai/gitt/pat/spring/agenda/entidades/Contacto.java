package edu.comillas.icai.gitt.pat.spring.agenda.entidades;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "contacto")
public class Contacto {
    public Contacto() {
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(nullable = false)
    @NotBlank
    @NotNull
    public String nombre;

    @Column(nullable = false)
    public int telefono;

    @Column
    @Email
    public String email;

    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id", nullable = false)
    public Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "category_id", referencedColumnName = "id", nullable = false)
    public Categoria categoria;

    public Contacto(String nombre, int telefono, Usuario usuario, Categoria categoria) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.usuario = usuario;
        this.categoria = categoria;
    }

    public Contacto(String nombre, int telefono, String email, Usuario usuario, Categoria categoria) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.usuario = usuario;
        this.categoria = categoria;
        this.email = email;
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

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public String getMail() {
        return email;
    }

    public void setMail(String email) {
        this.email = email;
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }
}




