package edu.comillas.icai.gitt.pat.spring.agenda.controladores;

import edu.comillas.icai.gitt.pat.spring.agenda.servicios.ServicioContacto;
import edu.comillas.icai.gitt.pat.spring.agenda.entidades.Contacto;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/contactos")
public class ControladorContacto {

   private final ServicioContacto servicioContacto;

    public ControladorContacto(ServicioContacto servicioContacto) {
        this.servicioContacto = servicioContacto;
    }

    //añadir contacto
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Contacto anadir(@RequestParam Long usuarioId, @RequestParam(required = false) Long categoriaId, @Valid @RequestBody Contacto nuevoContacto) {

        return servicioContacto.anadirContacto(usuarioId, categoriaId, nuevoContacto);
    }

    //listar y filtar contactos
    @GetMapping
    public Iterable<Contacto> listar(@RequestParam Long usuarioId, @RequestParam(required = false) Long categoriaId) {

        return servicioContacto.filtrarOListarContactos(usuarioId, categoriaId);
    }

    //editar contactos
    @PutMapping("/{id}")
    public ResponseEntity<Contacto> editar(@RequestParam Long usuarioId, @PathVariable Long id, @RequestParam(required = false) Long nuevaCategoriaId, @Valid @RequestBody Contacto datosNuevos) {

        try {
            return ResponseEntity.ok(servicioContacto.editarContacto(usuarioId, id, nuevaCategoriaId, datosNuevos));
        } catch (RuntimeException e) {
            return ResponseEntity.noContent().build();
        }

    }

    //borrar
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void borrar(@RequestParam Long usuarioId, @PathVariable Long id) {

        servicioContacto.borrarContacto(usuarioId, id);
    }
}
