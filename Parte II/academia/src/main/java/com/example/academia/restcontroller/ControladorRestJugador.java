package com.example.academia.restcontroller;

import com.example.academia.model.Jugador;
import com.example.academia.service.ServicioJugador;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/jugadores")
public class ControladorRestJugador {

    private final ServicioJugador servicioJugador;

    public ControladorRestJugador(ServicioJugador servicioJugador) {
        this.servicioJugador = servicioJugador;
    }

    @GetMapping
    public ResponseEntity<?> obtenerTodos() {
        return ResponseEntity.ok(servicioJugador.obtenerTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {
        Jugador jugador = servicioJugador.obtenerPorId(id);

        if (jugador == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No existe ningún jugador con id " + id);
        }

        return ResponseEntity.ok(jugador);
    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Jugador jugador) {
        if (jugador.getNombre() == null || jugador.getNombre().isBlank()) {
            return ResponseEntity.badRequest().body("El nombre es obligatorio");
        }

        if (jugador.getEmail() == null || jugador.getEmail().isBlank()) {
            return ResponseEntity.badRequest().body("El email es obligatorio");
        }

        if (jugador.getTelefono() == null || jugador.getTelefono().isBlank()) {
            return ResponseEntity.badRequest().body("El teléfono es obligatorio");
        }

        if (jugador.getNivel() == null || jugador.getNivel().isBlank()) {
            return ResponseEntity.badRequest().body("El nivel es obligatorio");
        }

        Jugador creado = servicioJugador.crear(jugador);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @RequestBody Jugador datosNuevos) {
        Jugador actualizado = servicioJugador.actualizar(id, datosNuevos);

        if (actualizado == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No existe ningún jugador con id " + id);
        }

        return ResponseEntity.ok(actualizado);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<?> actualizarParcialmente(@PathVariable Long id, @RequestBody Jugador cambios) {
        Jugador actualizado = servicioJugador.actualizarParcialmente(id, cambios);

        if (actualizado == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No existe ningún jugador con id " + id);
        }

        return ResponseEntity.ok(actualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        boolean eliminado = servicioJugador.eliminar(id);

        if (!eliminado) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No existe ningún jugador con id " + id);
        }

        return ResponseEntity.ok("Jugador eliminado correctamente");
    }
}