package com.example.academia.restcontroller;

import com.example.academia.model.Entrenador;
import com.example.academia.service.ServicioEntrenador;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/entrenadores")
public class ControladorRestEntrenador {

    private final ServicioEntrenador servicioEntrenador;

    public ControladorRestEntrenador(ServicioEntrenador servicioEntrenador) {
        this.servicioEntrenador = servicioEntrenador;
    }

    @GetMapping
    public ResponseEntity<?> obtenerTodos() {
        return ResponseEntity.ok(servicioEntrenador.obtenerTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable Long id) {
        Entrenador entrenador = servicioEntrenador.obtenerPorId(id);

        if (entrenador == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No existe ningún entrenador con id " + id);
        }

        return ResponseEntity.ok(entrenador);
    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Entrenador entrenador) {
        if (entrenador.getNombre() == null || entrenador.getNombre().isBlank()) {
            return ResponseEntity.badRequest().body("El nombre es obligatorio");
        }

        if (entrenador.getEmail() == null || entrenador.getEmail().isBlank()) {
            return ResponseEntity.badRequest().body("El email es obligatorio");
        }

        if (entrenador.getEspecialidad() == null || entrenador.getEspecialidad().isBlank()) {
            return ResponseEntity.badRequest().body("La especialidad es obligatoria");
        }

        Entrenador creado = servicioEntrenador.crear(entrenador);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @RequestBody Entrenador datosNuevos) {
        Entrenador actualizado = servicioEntrenador.actualizar(id, datosNuevos);

        if (actualizado == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No existe ningún entrenador con id " + id);
        }

        return ResponseEntity.ok(actualizado);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<?> actualizarParcialmente(@PathVariable Long id, @RequestBody Entrenador cambios) {
        Entrenador actualizado = servicioEntrenador.actualizarParcialmente(id, cambios);

        if (actualizado == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No existe ningún entrenador con id " + id);
        }

        return ResponseEntity.ok(actualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        boolean eliminado = servicioEntrenador.eliminar(id);

        if (!eliminado) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No existe ningún entrenador con id " + id);
        }

        return ResponseEntity.ok("Entrenador eliminado correctamente");
    }
}