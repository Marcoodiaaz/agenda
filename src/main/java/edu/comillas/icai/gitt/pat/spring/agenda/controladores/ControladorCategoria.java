package edu.comillas.icai.gitt.pat.spring.agenda.controladores;

import edu.comillas.icai.gitt.pat.spring.agenda.entidades.Categoria;
import edu.comillas.icai.gitt.pat.spring.agenda.servicios.ServicioCategoria;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/categorias")
public class ControladorCategoria {

    private final ServicioCategoria servicioCategoria;


    public ControladorCategoria(ServicioCategoria servicioCategoria) {
        this.servicioCategoria = servicioCategoria;
    }

    //crear la categoría
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Categoria crear(@RequestParam Long userId, @Valid @RequestBody Categoria nuevaCategoria){
        return servicioCategoria.crearCategoria(userId,nuevaCategoria);
    }

    //borrar la categoría
    // HTTP -get 1 delete http://localhost:8080/api/categorias/15 - 15 -> path variable
    // HTTP -get 1 delete http://localhost:8080/api/categorias?name=work - name -> request param = query param
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@RequestParam Long userId, @PathVariable Long id){
        servicioCategoria.borrarCategoria(userId,id);
    }


    //editar la categoría

    @PutMapping("/{id}")
    public Categoria editar(@RequestParam Long user, @PathVariable Long id, @Valid @RequestBody Categoria datos){
        return servicioCategoria.editarCategoria(user,id,datos);
    }

    //listas la categoría
    @GetMapping
    public Iterable<Categoria> listar(@RequestParam Long user_id){
        return servicioCategoria.listarCategoriasDelUsuario(user_id);
    }



}
