package com.example.academia.service;

import com.example.academia.model.Jugador;
import com.example.academia.repository.JugadorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServicioJugador {

    private final JugadorRepository jugadorRepository;

    public ServicioJugador(JugadorRepository jugadorRepository) {
        this.jugadorRepository = jugadorRepository;
    }

    public List<Jugador> obtenerTodos() {
        return jugadorRepository.findAll();
    }

    public Jugador obtenerPorId(Long id) {
        return jugadorRepository.findById(id).orElse(null);
    }

    public Jugador crear(Jugador jugador) {
        jugador.setId(null);
        return jugadorRepository.save(jugador);
    }

    public Jugador actualizar(Long id, Jugador datosNuevos) {
        Jugador jugador = jugadorRepository.findById(id).orElse(null);

        if (jugador == null) {
            return null;
        }

        jugador.setNombre(datosNuevos.getNombre());
        jugador.setEmail(datosNuevos.getEmail());
        jugador.setTelefono(datosNuevos.getTelefono());
        jugador.setNivel(datosNuevos.getNivel());

        return jugadorRepository.save(jugador);
    }

    public Jugador actualizarParcialmente(Long id, Jugador cambios) {
        Jugador jugador = jugadorRepository.findById(id).orElse(null);

        if (jugador == null) {
            return null;
        }

        if (cambios.getNombre() != null && !cambios.getNombre().isBlank()) {
            jugador.setNombre(cambios.getNombre());
        }

        if (cambios.getEmail() != null && !cambios.getEmail().isBlank()) {
            jugador.setEmail(cambios.getEmail());
        }

        if (cambios.getTelefono() != null && !cambios.getTelefono().isBlank()) {
            jugador.setTelefono(cambios.getTelefono());
        }

        if (cambios.getNivel() != null && !cambios.getNivel().isBlank()) {
            jugador.setNivel(cambios.getNivel());
        }

        return jugadorRepository.save(jugador);
    }

    public boolean eliminar(Long id) {
        if (!jugadorRepository.existsById(id)) {
            return false;
        }

        jugadorRepository.deleteById(id);
        return true;
    }
}