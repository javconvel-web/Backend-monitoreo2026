package com.empresa.controller;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.format.annotation.DateTimeFormat;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.empresa.entity.Revista;
import com.empresa.service.RevistaService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/revistas")
@CrossOrigin("http://localhost:4200")
public class RevistaController {

	private final RevistaService revistaService;

    // GET: Listar todas
    @GetMapping
    public ResponseEntity<List<Revista>> listarTodas() {
        return ResponseEntity.ok(revistaService.listarTodas());
    }

    // GET: Buscar por ID
    @GetMapping("/{id}")
    public ResponseEntity<Revista> obtenerPorId(@PathVariable Integer id) {
        return revistaService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST: Crear Revista
 // POST: Crear Revista
    @PostMapping
    public ResponseEntity<?> registrar(@RequestBody Revista revista) {
        Map<String, Object> salida = new HashMap<>();
        revista.setIdRevista(null); // Asegurarse de que el ID sea nulo para crear un nuevo registro
        Revista nueva = revistaService.registrar(revista);
        salida.put("mensaje", "Revista registrada exitosamente de ID >>>> " + nueva.getIdRevista());
        return ResponseEntity.status(HttpStatus.CREATED).body(salida);
    }

    // PUT: Actualizar Revista
 // PUT: Actualizar Revista
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Integer id, @RequestBody Revista revista) {
        Map<String, Object> salida = new HashMap<>();
        try {
            Revista actualizada = revistaService.actualizar(id, revista);
            salida.put("mensaje", "Revista actualizada exitosamente de ID >>>> " + actualizada.getIdRevista());
            return ResponseEntity.ok(salida);
        } catch (RuntimeException e) {
            salida.put("mensaje", "No se encontró la revista con ID >>>> " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(salida);
        }
    }
    // DELETE: Eliminar Revista
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        if (revistaService.eliminar(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    // GET: Consulta por rango de fecha de creación
    // Ejemplo REST: GET /api/revistas/por-fecha-creacion?inicio=2020-01-01&fin=2023-12-31
    @GetMapping("/por-fecha-creacion")
    public ResponseEntity<List<Revista>> buscarPorRangoFechaCreacion(
            @RequestParam("inicio") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaInicio,
            @RequestParam("fin") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin) {
        List<Revista> revistas = revistaService.buscarPorRangoFechaCreacion(fechaInicio, fechaFin);
        return ResponseEntity.ok(revistas);
    }
    
    @GetMapping("/consultaDinamica")
    public ResponseEntity<List<Revista>> consulta(
            @RequestParam(name = "nombre", required = false, defaultValue = "") String vnombre,
            @RequestParam(name = "fechaCreacion", required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate vfechaCreacion,
            @RequestParam(name = "tipoRevista", required = false, defaultValue = "-1") int vtipoRevista,
            @RequestParam(name = "pais", required = false, defaultValue = "-1") int vpais,
            @RequestParam(name = "estado", required = false, defaultValue = "-1") int vestado) {

        List<Revista> lista = revistaService.consultaDinamica(
                "%" + vnombre.trim().toLowerCase() + "%",
                vfechaCreacion,
                vtipoRevista,
                vpais,
                vestado);

        return ResponseEntity.ok(lista);
    }
}