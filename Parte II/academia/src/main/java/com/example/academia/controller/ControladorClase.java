package com.example.academia.controller;

import com.example.academia.model.Clase;
import com.example.academia.service.ServicioClase;
import com.example.academia.service.ServicioEntrenador;
import com.example.academia.service.ServicioJugador;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class ControladorClase {

    private final ServicioClase servicioClase;
    private final ServicioEntrenador servicioEntrenador;
    private final ServicioJugador servicioJugador;

    public ControladorClase(
            ServicioClase servicioClase,
            ServicioEntrenador servicioEntrenador,
            ServicioJugador servicioJugador
    ) {
        this.servicioClase = servicioClase;
        this.servicioEntrenador = servicioEntrenador;
        this.servicioJugador = servicioJugador;
    }

    @GetMapping("/clases")
    public String listarClases(Model model) {
        model.addAttribute("clases", servicioClase.obtenerTodas());
        return "clases";
    }

    @GetMapping("/clases/nueva")
    public String mostrarFormularioNueva(Model model) {
        model.addAttribute("clase", new Clase());
        model.addAttribute("entrenadores", servicioEntrenador.obtenerTodos());
        model.addAttribute("jugadores", servicioJugador.obtenerTodos());

        return "formulario-clase";
    }

    @PostMapping("/clases/guardar")
    public String guardarClase(
            @RequestParam(required = false) Long id,
            @RequestParam String titulo,
            @RequestParam String nivel,
            @RequestParam Integer duracionMinutos,
            @RequestParam String pista,
            @RequestParam(required = false) Long idEntrenador,
            @RequestParam(required = false) List<Long> idsJugadores
    ) {
        servicioClase.guardarConRelaciones(
                id,
                titulo,
                nivel,
                duracionMinutos,
                pista,
                idEntrenador,
                idsJugadores
        );

        return "redirect:/clases";
    }

    @GetMapping("/clases/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        Clase clase = servicioClase.obtenerPorId(id);

        if (clase == null) {
            return "redirect:/clases";
        }

        model.addAttribute("clase", clase);
        model.addAttribute("entrenadores", servicioEntrenador.obtenerTodos());
        model.addAttribute("jugadores", servicioJugador.obtenerTodos());

        return "formulario-clase";
    }

    @GetMapping("/clases/cambiar-pista/{id}")
    public String mostrarFormularioCambiarPista(@PathVariable Long id, Model model) {
        Clase clase = servicioClase.obtenerPorId(id);

        if (clase == null) {
            return "redirect:/clases";
        }

        model.addAttribute("clase", clase);

        return "formulario-pista-clase";
    }

    @PostMapping("/clases/cambiar-pista/{id}")
    public String cambiarPista(@PathVariable Long id, @RequestParam String pista) {
        Clase cambios = new Clase();
        cambios.setPista(pista);

        servicioClase.actualizarParcialmente(id, cambios);

        return "redirect:/clases";
    }

    @GetMapping("/clases/eliminar/{id}")
    public String eliminarClase(@PathVariable Long id) {
        servicioClase.eliminar(id);
        return "redirect:/clases";
    }
}