package com.example.academia.restcontroller;

import com.example.academia.model.Clase;
import com.example.academia.service.ServicioClase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/clases")
public class ControladorRestClase {

    private final ServicioClase servicioClase;

    public ControladorRestClase(ServicioClase servicioClase) {
        this.servicioClase = servicioClase;
    }

    @GetMapping
    public List<Clase> obtenerTodas() {
        return servicioClase.obtenerTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Clase> obtenerPorId(@PathVariable Long id) {
        Clase clase = servicioClase.obtenerPorId(id);

        if (clase == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(clase);
    }

   
    @PostMapping
    public ResponseEntity<Clase> crear(
            @RequestBody Clase clase,
            @RequestParam(required = false) Long idEntrenador,
            @RequestParam(required = false) List<Long> idsJugadores
    ) {
        if (idEntrenador == null) {
            return ResponseEntity.badRequest().build();
        }

        Clase claseGuardada = servicioClase.guardarConRelaciones(
                null,
                clase.getTitulo(),
                clase.getNivel(),
                clase.getDuracionMinutos(),
                clase.getPista(),
                idEntrenador,
                idsJugadores
        );

        if (claseGuardada == null) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok(claseGuardada);
    }

    /*
        Para actualizar una clase completa desde la API REST también exigimos entrenador,
        porque una clase no debe quedar sin entrenador.
    */
    @PutMapping("/{id}")
    public ResponseEntity<Clase> actualizar(
            @PathVariable Long id,
            @RequestBody Clase clase,
            @RequestParam(required = false) Long idEntrenador,
            @RequestParam(required = false) List<Long> idsJugadores
    ) {
        if (idEntrenador == null) {
            return ResponseEntity.badRequest().build();
        }

        Clase claseActualizada = servicioClase.guardarConRelaciones(
                id,
                clase.getTitulo(),
                clase.getNivel(),
                clase.getDuracionMinutos(),
                clase.getPista(),
                idEntrenador,
                idsJugadores
        );

        if (claseActualizada == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(claseActualizada);
    }

    /*
        PATCH modifica solo algunos campos.
        No exige mandar entrenador porque puede utilizarse solo para cambiar la pista.
    */
    @PatchMapping("/{id}")
    public ResponseEntity<Clase> actualizarParcialmente(
            @PathVariable Long id,
            @RequestBody Clase cambios
    ) {
        Clase claseActualizada = servicioClase.actualizarParcialmente(id, cambios);

        if (claseActualizada == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(claseActualizada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        boolean eliminada = servicioClase.eliminar(id);

        if (!eliminada) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}