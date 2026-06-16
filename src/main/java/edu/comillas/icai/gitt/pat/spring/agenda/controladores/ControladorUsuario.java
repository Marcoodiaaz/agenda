package edu.comillas.icai.gitt.pat.spring.agenda.controladores;

import edu.comillas.icai.gitt.pat.spring.agenda.entidades.Usuario;
import edu.comillas.icai.gitt.pat.spring.agenda.servicios.ServicioUsuario;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/usuarios")
public class ControladorUsuario {

    private final ServicioUsuario servicioUsuario;


    public ControladorUsuario(ServicioUsuario servicioUsuario) {
        this.servicioUsuario = servicioUsuario;
    }

    //Registrar usuario
    @PostMapping("/registro")
    @ResponseStatus(HttpStatus.CREATED)
    public Usuario registrar(@Valid @RequestBody Usuario nuevoUsuario){
        return servicioUsuario.registrarUsuario(nuevoUsuario);
    }

    //Login
    @PostMapping("/login")
    public Usuario login (@RequestBody Usuario credenciales){
        return servicioUsuario.login(credenciales.email, credenciales.contrasena);
    }








}
