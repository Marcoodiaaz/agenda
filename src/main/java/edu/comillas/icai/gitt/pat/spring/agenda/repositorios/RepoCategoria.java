package edu.comillas.icai.gitt.pat.spring.agenda.repositorios;

import edu.comillas.icai.gitt.pat.spring.agenda.entidades.Categoria;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface RepoCategoria extends CrudRepository<Categoria,Long> {
    Iterable<Categoria> findByUsuarioId(Long id);

    Optional<Categoria> findByNombre(@NotBlank String nuevaCategoria);
}
