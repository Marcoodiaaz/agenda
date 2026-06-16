package edu.comillas.icai.gitt.pat.spring.agenda.repositorios;

import edu.comillas.icai.gitt.pat.spring.agenda.entidades.Contacto;
import edu.comillas.icai.gitt.pat.spring.agenda.entidades.Usuario;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface RepoUsuario extends CrudRepository<Usuario,Long> {
    Optional<Usuario> findByEmail(String email);

    Optional<Usuario> findById(Long usuarioId);
}
