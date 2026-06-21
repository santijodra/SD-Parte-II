package com.example.academia.service;

import com.example.academia.model.Clase;
import com.example.academia.model.Entrenador;
import com.example.academia.model.Jugador;
import com.example.academia.repository.ClaseRepository;
import com.example.academia.repository.EntrenadorRepository;
import com.example.academia.repository.JugadorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServicioClase {

    private final ClaseRepository claseRepository;
    private final EntrenadorRepository entrenadorRepository;
    private final JugadorRepository jugadorRepository;

    public ServicioClase(
            ClaseRepository claseRepository,
            EntrenadorRepository entrenadorRepository,
            JugadorRepository jugadorRepository
    ) {
        this.claseRepository = claseRepository;
        this.entrenadorRepository = entrenadorRepository;
        this.jugadorRepository = jugadorRepository;
    }

    public List<Clase> obtenerTodas() {
        return claseRepository.findAll();
    }

    public Clase obtenerPorId(Long id) {
        return claseRepository.findById(id).orElse(null);
    }

    public Clase crear(Clase clase) {
        clase.setId(null);
        return claseRepository.save(clase);
    }

    public Clase actualizar(Long id, Clase datosNuevos) {
        Clase clase = claseRepository.findById(id).orElse(null);

        if (clase == null) {
            return null;
        }

        clase.setTitulo(datosNuevos.getTitulo());
        clase.setNivel(datosNuevos.getNivel());
        clase.setDuracionMinutos(datosNuevos.getDuracionMinutos());
        clase.setPista(datosNuevos.getPista());

        return claseRepository.save(clase);
    }

    public Clase actualizarParcialmente(Long id, Clase cambios) {
        Clase clase = claseRepository.findById(id).orElse(null);

        if (clase == null) {
            return null;
        }

        if (cambios.getTitulo() != null && !cambios.getTitulo().isBlank()) {
            clase.setTitulo(cambios.getTitulo());
        }

        if (cambios.getNivel() != null && !cambios.getNivel().isBlank()) {
            clase.setNivel(cambios.getNivel());
        }

        if (cambios.getDuracionMinutos() != null) {
            clase.setDuracionMinutos(cambios.getDuracionMinutos());
        }

        if (cambios.getPista() != null && !cambios.getPista().isBlank()) {
            clase.setPista(cambios.getPista());
        }

        return claseRepository.save(clase);
    }

    public boolean eliminar(Long id) {
        if (!claseRepository.existsById(id)) {
            return false;
        }

        claseRepository.deleteById(id);
        return true;
    }

   
    public Clase asignarEntrenador(Long idClase, Long idEntrenador) {
        Clase clase = claseRepository.findById(idClase).orElse(null);
        Entrenador entrenador = entrenadorRepository.findById(idEntrenador).orElse(null);

        if (clase == null || entrenador == null) {
            return null;
        }

        clase.setEntrenador(entrenador);
        return claseRepository.save(clase);
    }

   
    public Clase inscribirJugador(Long idClase, Long idJugador) {
        Clase clase = claseRepository.findById(idClase).orElse(null);
        Jugador jugador = jugadorRepository.findById(idJugador).orElse(null);

        if (clase == null || jugador == null) {
            return null;
        }

        if (!clase.getJugadores().contains(jugador)) {
            clase.getJugadores().add(jugador);
        }

        return claseRepository.save(clase);
    }

    public Clase quitarJugador(Long idClase, Long idJugador) {
        Clase clase = claseRepository.findById(idClase).orElse(null);
        Jugador jugador = jugadorRepository.findById(idJugador).orElse(null);

        if (clase == null || jugador == null) {
            return null;
        }

        clase.getJugadores().remove(jugador);

        return claseRepository.save(clase);
    }

   
    public Clase guardarConRelaciones(
            Long idClase,
            String titulo,
            String nivel,
            Integer duracionMinutos,
            String pista,
            Long idEntrenador,
            List<Long> idsJugadores
    ) {
        Clase clase;

        if (idClase == null) {
            clase = new Clase();
        } else {
            clase = claseRepository.findById(idClase).orElse(new Clase());
            clase.setId(idClase);
        }

        clase.setTitulo(titulo);
        clase.setNivel(nivel);
        clase.setDuracionMinutos(duracionMinutos);
        clase.setPista(pista);

        if (idEntrenador != null) {
            Entrenador entrenador = entrenadorRepository.findById(idEntrenador).orElse(null);
            clase.setEntrenador(entrenador);
        } else {
            clase.setEntrenador(null);
        }

        clase.getJugadores().clear();

        if (idsJugadores != null) {
            for (Long idJugador : idsJugadores) {
                Jugador jugador = jugadorRepository.findById(idJugador).orElse(null);

                if (jugador != null) {
                    clase.getJugadores().add(jugador);
                }
            }
        }

        return claseRepository.save(clase);
    }
}