package com.example.academia.controller;

import com.example.academia.model.Entrenador;
import com.example.academia.service.ServicioEntrenador;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ControladorEntrenador {

    private final ServicioEntrenador servicioEntrenador;

    public ControladorEntrenador(ServicioEntrenador servicioEntrenador) {
        this.servicioEntrenador = servicioEntrenador;
    }

    @GetMapping("/entrenadores")
    public String listarEntrenadores(Model model) {
        model.addAttribute("entrenadores", servicioEntrenador.obtenerTodos());
        return "entrenadores";
    }

    @GetMapping("/entrenadores/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("entrenador", new Entrenador());
        return "formulario-entrenador";
    }

    @PostMapping("/entrenadores/guardar")
    public String guardarEntrenador(Entrenador entrenador) {
        if (entrenador.getId() == null) {
            servicioEntrenador.crear(entrenador);
        } else {
            servicioEntrenador.actualizar(entrenador.getId(), entrenador);
        }

        return "redirect:/entrenadores";
    }

    @GetMapping("/entrenadores/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        Entrenador entrenador = servicioEntrenador.obtenerPorId(id);

        if (entrenador == null) {
            return "redirect:/entrenadores";
        }

        model.addAttribute("entrenador", entrenador);
        return "formulario-entrenador";
    }

    @GetMapping("/entrenadores/cambiar-especialidad/{id}")
    public String mostrarFormularioCambiarEspecialidad(@PathVariable Long id, Model model) {
        Entrenador entrenador = servicioEntrenador.obtenerPorId(id);

        if (entrenador == null) {
            return "redirect:/entrenadores";
        }

        model.addAttribute("entrenador", entrenador);
        return "formulario-especialidad-entrenador";
    }

    @PostMapping("/entrenadores/cambiar-especialidad/{id}")
    public String cambiarEspecialidad(@PathVariable Long id, @RequestParam String especialidad) {
        Entrenador cambios = new Entrenador();
        cambios.setEspecialidad(especialidad);

        servicioEntrenador.actualizarParcialmente(id, cambios);

        return "redirect:/entrenadores";
    }

    @GetMapping("/entrenadores/eliminar/{id}")
    public String eliminarEntrenador(@PathVariable Long id) {
        servicioEntrenador.eliminar(id);
        return "redirect:/entrenadores";
    }
}