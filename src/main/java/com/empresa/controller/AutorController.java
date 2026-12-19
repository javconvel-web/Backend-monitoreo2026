
package com.empresa.controller;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;

import com.empresa.entity.Autor;
import com.empresa.service.AutorService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/autor")
@RequiredArgsConstructor
@CrossOrigin("http://localhost:4200")
public class AutorController {

    private final AutorService service;
    
    @GetMapping("/consultaDinamica")
    public ResponseEntity<List<Autor>> consultaDinamica(
            @RequestParam(defaultValue = "") String nombres,
            @RequestParam(defaultValue = "") String apellidos,
            @RequestParam(defaultValue = "-1") int pais,
            @RequestParam(defaultValue = "-1") int grado,
            @RequestParam(defaultValue = "-1") int estado) {

        List<Autor> lista = service.consultaDinamica(
                "%" + nombres.trim().toLowerCase() + "%",
                "%" + apellidos.trim().toLowerCase() + "%",
                pais,
                grado,
                estado
        );

        return ResponseEntity.ok(lista);
    }

    @GetMapping
    public ResponseEntity<List<Autor>> listarTodos() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Autor> obtenerPorId(@PathVariable Integer id) {
        return service.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> registro(@RequestBody Autor obj) {
        obj.setIdAutor(0);
        obj.setFechaRegistro(LocalDateTime.now());
        obj.setFechaActualizacion(LocalDateTime.now());
        obj.setEstado(1);

        Autor objSalida = service.insertaAutor(obj);

        Map<String, Object> salida = new HashMap<>();
        salida.put("data", objSalida);
        salida.put("mensaje", "Registro exitoso con ID ==> " + objSalida.getIdAutor());

        return ResponseEntity.status(HttpStatus.CREATED).body(salida);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Integer id, @RequestBody Autor obj) {
        Map<String, Object> salida = new HashMap<>();

        try {
            Autor actualizado = service.actualizar(id, obj);
            salida.put("mensaje", "Autor actualizado exitosamente con ID ==> " + actualizado.getIdAutor());
            return ResponseEntity.ok(salida);
        } catch (RuntimeException e) {
            salida.put("mensaje", "No se encontró el autor con ID ==> " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(salida);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Integer id) {
        if (service.eliminar(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
