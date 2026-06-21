package com.example.academia.service;

import com.example.academia.model.Entrenador;
import com.example.academia.repository.EntrenadorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServicioEntrenador {

    private final EntrenadorRepository entrenadorRepository;

    public ServicioEntrenador(EntrenadorRepository entrenadorRepository) {
        this.entrenadorRepository = entrenadorRepository;
    }

    public List<Entrenador> obtenerTodos() {
        return entrenadorRepository.findAll();
    }

    public Entrenador obtenerPorId(Long id) {
        return entrenadorRepository.findById(id).orElse(null);
    }

    public Entrenador crear(Entrenador entrenador) {
        entrenador.setId(null);
        return entrenadorRepository.save(entrenador);
    }

    public Entrenador actualizar(Long id, Entrenador datosNuevos) {
        Entrenador entrenador = entrenadorRepository.findById(id).orElse(null);

        if (entrenador == null) {
            return null;
        }

        entrenador.setNombre(datosNuevos.getNombre());
        entrenador.setEmail(datosNuevos.getEmail());
        entrenador.setEspecialidad(datosNuevos.getEspecialidad());

        return entrenadorRepository.save(entrenador);
    }

    public Entrenador actualizarParcialmente(Long id, Entrenador cambios) {
        Entrenador entrenador = entrenadorRepository.findById(id).orElse(null);

        if (entrenador == null) {
            return null;
        }

        if (cambios.getNombre() != null && !cambios.getNombre().isBlank()) {
            entrenador.setNombre(cambios.getNombre());
        }

        if (cambios.getEmail() != null && !cambios.getEmail().isBlank()) {
            entrenador.setEmail(cambios.getEmail());
        }

        if (cambios.getEspecialidad() != null && !cambios.getEspecialidad().isBlank()) {
            entrenador.setEspecialidad(cambios.getEspecialidad());
        }

        return entrenadorRepository.save(entrenador);
    }

    public boolean eliminar(Long id) {
        if (!entrenadorRepository.existsById(id)) {
            return false;
        }

        entrenadorRepository.deleteById(id);
        return true;
    }
}