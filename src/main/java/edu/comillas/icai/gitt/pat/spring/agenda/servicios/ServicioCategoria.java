package edu.comillas.icai.gitt.pat.spring.agenda.servicios;

import edu.comillas.icai.gitt.pat.spring.agenda.entidades.Categoria;
import edu.comillas.icai.gitt.pat.spring.agenda.entidades.Usuario;
import edu.comillas.icai.gitt.pat.spring.agenda.repositorios.RepoCategoria;
import edu.comillas.icai.gitt.pat.spring.agenda.repositorios.RepoContacto;
import edu.comillas.icai.gitt.pat.spring.agenda.repositorios.RepoUsuario;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ServicioCategoria {

    private final RepoCategoria repoCategoria;
    private final RepoUsuario repoUsuario;
    private final RepoContacto repoContacto ;

    public ServicioCategoria(RepoCategoria repoCategoria, RepoUsuario repoUsuario, RepoContacto repoContacto) {
        this.repoCategoria = repoCategoria;
        this.repoUsuario = repoUsuario;
        this.repoContacto = repoContacto;
    }

    public Categoria crearCategoria(Long id_usuario, Categoria nuevaCategoria){
        // Valido que el usuario que crea la categoría existe
        Optional<Usuario> usuarioEncontrado = repoUsuario.findById(id_usuario);
        if (usuarioEncontrado.isEmpty()) {
            throw new RuntimeException("El usuario proporcionado no existe");
        }
        // Optional<Categoria> cat = repoCategoria.findByNombre(nuevaCategoria.nombre); Preguntar esta lógica
        nuevaCategoria.usuario=usuarioEncontrado.get();

        return repoCategoria.save(nuevaCategoria);
    }

    public Categoria editarCategoria(Long id_usuario, Long categoria_id, Categoria nuevaCategoria){
        //Compruebo que existe la categoria a modificar
        Optional<Categoria> cat = repoCategoria.findById(categoria_id);
        if(cat.isEmpty()){
            throw new RuntimeException("No existe esta categoría");

        }
        Categoria categoriaExistente = cat.get();

        // Valido que la categoria pertenenzca a quien la quiere modificar
        if (categoriaExistente.usuario.id != id_usuario) {
            throw new RuntimeException("No puedes modificar esta categoria");
        }

        categoriaExistente.nombre=nuevaCategoria.nombre;

        return repoCategoria.save(categoriaExistente);
    }

    public void borrarCategoria(Long id_usuario, Long categoria_id){
        //Compruebo que existe la categoria a modificar
        Optional<Categoria> cat = repoCategoria.findById(categoria_id);
        if(cat.isEmpty()){
            throw new RuntimeException("No existe esta categoría");

        }
        Categoria categoriaExistente = cat.get();

        // Valido que la categoria pertenenzca a quien la quiere modificar
        if (categoriaExistente.usuario.id != id_usuario) {
            throw new RuntimeException("No puedes modificar esta categoria");
        }

        repoCategoria.deleteById(categoriaExistente.id);


    }

    public Iterable<Categoria> listarCategoriasDelUsuario(Long id_usuario){
        //Compruebo que existe la categoria a modificar
        Optional<Usuario> user = repoUsuario.findById(id_usuario);
        if(user.isEmpty()){
            throw new RuntimeException("No existe este usuario");

        }

        return repoCategoria.findByUsuarioId(id_usuario);

    }



}
