package com.example.academia.controller;

import com.example.academia.model.Jugador;
import com.example.academia.service.ServicioJugador;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ControladorJugador {

    private final ServicioJugador servicioJugador;

    public ControladorJugador(ServicioJugador servicioJugador) {
        this.servicioJugador = servicioJugador;
    }

    @GetMapping("/jugadores")
    public String listarJugadores(Model model) {
        model.addAttribute("jugadores", servicioJugador.obtenerTodos());
        return "jugadores";
    }

    @GetMapping("/jugadores/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("jugador", new Jugador());
        return "formulario-jugador";
    }

    @PostMapping("/jugadores/guardar")
    public String guardarJugador(Jugador jugador) {
        if (jugador.getId() == null) {
            servicioJugador.crear(jugador);
        } else {
            servicioJugador.actualizar(jugador.getId(), jugador);
        }

        return "redirect:/jugadores";
    }

    @GetMapping("/jugadores/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        Jugador jugador = servicioJugador.obtenerPorId(id);

        if (jugador == null) {
            return "redirect:/jugadores";
        }

        model.addAttribute("jugador", jugador);
        return "formulario-jugador";
    }

    @GetMapping("/jugadores/cambiar-nivel/{id}")
    public String mostrarFormularioCambiarNivel(@PathVariable Long id, Model model) {
        Jugador jugador = servicioJugador.obtenerPorId(id);

        if (jugador == null) {
            return "redirect:/jugadores";
        }

        model.addAttribute("jugador", jugador);
        return "formulario-nivel-jugador";
    }

    @PostMapping("/jugadores/cambiar-nivel/{id}")
    public String cambiarNivel(@PathVariable Long id, @RequestParam String nivel) {
        Jugador cambios = new Jugador();
        cambios.setNivel(nivel);

        servicioJugador.actualizarParcialmente(id, cambios);

        return "redirect:/jugadores";
    }

    @GetMapping("/jugadores/eliminar/{id}")
    public String eliminarJugador(@PathVariable Long id) {
        servicioJugador.eliminar(id);
        return "redirect:/jugadores";
    }
}