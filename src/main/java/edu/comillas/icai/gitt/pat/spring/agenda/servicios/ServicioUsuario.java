package edu.comillas.icai.gitt.pat.spring.agenda.servicios;

import edu.comillas.icai.gitt.pat.spring.agenda.entidades.Usuario;
import edu.comillas.icai.gitt.pat.spring.agenda.repositorios.RepoCategoria;
import edu.comillas.icai.gitt.pat.spring.agenda.repositorios.RepoContacto;
import edu.comillas.icai.gitt.pat.spring.agenda.repositorios.RepoUsuario;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ServicioUsuario {

    private final RepoUsuario repoUsuario;


    public ServicioUsuario(RepoUsuario repoUsuario) {
        this.repoUsuario = repoUsuario;
    }


    public Usuario registrarUsuario(Usuario nuevoUsuario){
        //Comprobamos que no esté el email
        Optional<Usuario> usuarioExistente = repoUsuario.findByEmail(nuevoUsuario.email);
        if (usuarioExistente.isPresent()){
            throw new RuntimeException("Ya está el email en la base de ddatos");
        }
        return repoUsuario.save(nuevoUsuario);

    }

    //Lógica del Login

    public Usuario login(String email, String contrasena){
        //Comprobamos que existe el email
        Optional<Usuario> usuarioExistente = repoUsuario.findByEmail(email);
        if (usuarioExistente.isEmpty()){
            throw new RuntimeException("No existe este email en la base de datos");
        }
        Usuario usuario = usuarioExistente.get();

        //comprobar la contra
        if(usuario.contrasena != contrasena){
            throw new RuntimeException("La contraseña no es correcta");
        }
        return usuario;

    }


}
