package edu.comillas.icai.gitt.pat.spring.agenda.repositorios;

import edu.comillas.icai.gitt.pat.spring.agenda.entidades.Categoria;
import edu.comillas.icai.gitt.pat.spring.agenda.entidades.Contacto;
import org.springframework.data.repository.CrudRepository;

public interface RepoContacto extends CrudRepository<Contacto,Long> {
    Iterable<Contacto> findByUsuarioId (Long id);
    Iterable<Contacto> findByUsuarioIdAndCategoria (Long usuario_id, Long categoria_id);

    //2SELECT c from Contacto c WHERE c.name LIKE :name

}
