package edu.comillas.icai.gitt.pat.spring.agenda.servicios;

import edu.comillas.icai.gitt.pat.spring.agenda.entidades.Categoria;
import edu.comillas.icai.gitt.pat.spring.agenda.entidades.Contacto;
import edu.comillas.icai.gitt.pat.spring.agenda.entidades.Usuario;
import edu.comillas.icai.gitt.pat.spring.agenda.repositorios.RepoCategoria;
import edu.comillas.icai.gitt.pat.spring.agenda.repositorios.RepoContacto;
import edu.comillas.icai.gitt.pat.spring.agenda.repositorios.RepoUsuario;
import org.springframework.stereotype.Service;


import java.util.Optional;

@Service
public class ServicioContacto {
    private final RepoCategoria repoCategoria;
    private final RepoUsuario repoUsuario;
    private final RepoContacto repoContacto ;


    public ServicioContacto(RepoCategoria repoCategoria, RepoContacto repoContacto, RepoUsuario repoUsuario){
        this.repoCategoria=repoCategoria;
        this.repoUsuario=repoUsuario;
        this.repoContacto=repoContacto;
    }

    public Contacto anadirContacto(Long usuario_id, Long categoria_id, Contacto nuevoContacto){
        Optional<Usuario> usuarioEncontrado = repoUsuario.findById(usuario_id);
        if (usuarioEncontrado.isEmpty()) {
            throw new RuntimeException("El usuario no existe");
        }
        nuevoContacto.usuario = usuarioEncontrado.get();

        if(categoria_id!= null){
            Optional<Categoria> categoriaEncontrada= repoCategoria.findById(categoria_id);
            if(categoriaEncontrada.isEmpty()){
                throw new RuntimeException("La categoría no existe, pruebe a crearla primero");
            }

            //para mejorar la seguridad, se me ocurrió comprobar que la categoría encontrada correspondía al usuario que la solicitó

            if(categoriaEncontrada.get().usuario.id != usuario_id){
                throw new RuntimeException("Esta categoría no corresponde a este usuario");
            }
            nuevoContacto.categoria= categoriaEncontrada.get();

        } else {
            nuevoContacto.categoria= null;
        }

        return repoContacto.save(nuevoContacto);
    }

    public Contacto editarContacto(Long usuario_id, Long contacto_id, Long nuevaCategoria, Contacto nuevosdatos){
        Optional<Contacto> contactoEncontrado = repoContacto.findById(contacto_id); //encontrar el contacto
        if (contactoEncontrado.isEmpty()) {
            throw new RuntimeException("El contacto no existe");
        }
        Contacto contactoAModificar = contactoEncontrado.get();

        if(nuevaCategoria!= null){
            Optional<Categoria> categoriaBuscada= repoCategoria.findById(nuevaCategoria);
            if(categoriaBuscada.isEmpty()){
                throw new RuntimeException("La categoría no existe, pruebe a crearla primero");
            }

            //para mejorar la seguridad, se me ocurrió comprobar que la categoría encontrada correspondía al usuario que la solicitó

            if(categoriaBuscada.get().usuario.id != usuario_id){
                throw new RuntimeException("Esta categoría no corresponde a este usuario");
            }
            contactoAModificar.categoria= categoriaBuscada.get();

        }

        if (contactoAModificar.usuario.id != usuario_id){
            throw new RuntimeException("No tienes permiso para modificar este contacto");
        }

        contactoAModificar.nombre=nuevosdatos.nombre;
        contactoAModificar.email=nuevosdatos.email;
        contactoAModificar.telefono=nuevosdatos.telefono;


        return repoContacto.save(contactoAModificar);
    }



    public void borrarContacto(Long usuario_id, Long contacto_id){
        Optional<Contacto> contactoEncontrado = repoContacto.findById(contacto_id); //encontrar el contacto
        if (contactoEncontrado.isEmpty()) {
            throw new RuntimeException("El contacto no existe, por lo que no puedes borrarlo");
        }
        Contacto contactoABorrar = contactoEncontrado.get();

        if (contactoABorrar.usuario.id != usuario_id){
            throw new RuntimeException("No tienes permiso para eliminar este contacto");
        }

        repoContacto.deleteById(contactoABorrar.getId());
        // otras alternativas a este código: repoContacto.deleteById(contactoABorrar); (ya le puedes pasar todo porque lo has filtrado antes)
        // o repoContacto.deleteById(contacto_id) directamente con lo que manda el usuario
    }

    public Iterable<Contacto> filtrarOListarContactos (Long usuario_id, Long categoria_id){
        Optional<Usuario> usuarioEncontrado = repoUsuario.findById(usuario_id);
        if(usuarioEncontrado.isEmpty()){
            throw new RuntimeException("El usuario no existe");
        }
        // puede ser que te den categoría o que no la den . Si no la dan , devolvemos todos los contactos del usuario.

        if(categoria_id==null){
            return repoContacto.findByUsuarioId(usuario_id);
        }
        Optional<Categoria> categoriaEncontrada = repoCategoria.findById(categoria_id);
        if(categoriaEncontrada.isEmpty()){
                throw new RuntimeException("La categoría no existe, pruebe a crearla primero");
        }

            //para mejorar la seguridad, se me ocurrió comprobar que la categoría encontrada correspondía al usuario que la solicitó

        if(categoriaEncontrada.get().usuario.id != usuario_id){
                throw new RuntimeException("Esta categoría no corresponde a este usuario");
        }

        return repoContacto.findByUsuarioIdAndCategoria(usuario_id,categoria_id);

    }

}
