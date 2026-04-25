package com.parqueadero.parqueadero.controller;

import com.parqueadero.parqueadero.entity.Espacio;
import com.parqueadero.parqueadero.repository.EspacioRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/espacios")
@CrossOrigin(origins = "http://localhost:3000") // 🔥 ESTA ES LA CLAVE
public class EspacioController {

    @Autowired
    private EspacioRepository espacioRepository;

    // LISTAR
    @GetMapping
    public List<Espacio> listar() {
        return espacioRepository.findAll();
    }

    // CREAR
    @PostMapping
    public ResponseEntity<?> crear(@Valid @RequestBody Espacio espacio, BindingResult result) {

        if (result.hasErrors()) {
            Map<String, String> errores = new HashMap<>();

            result.getFieldErrors().forEach(error -> {
                errores.put(error.getField(), error.getDefaultMessage());
            });

            return ResponseEntity.badRequest().body(errores);
        }

        return ResponseEntity.ok(espacioRepository.save(espacio));
    }

    // ACTUALIZAR
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Integer id,
                                        @Valid @RequestBody Espacio espacio,
                                        BindingResult result) {

        if (result.hasErrors()) {
            Map<String, String> errores = new HashMap<>();

            result.getFieldErrors().forEach(error -> {
                errores.put(error.getField(), error.getDefaultMessage());
            });

            return ResponseEntity.badRequest().body(errores);
        }

        espacio.setIdEspacio(id);
        return ResponseEntity.ok(espacioRepository.save(espacio));
    }

    // ELIMINAR
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Integer id) {
        espacioRepository.deleteById(id);
        return ResponseEntity.ok("Espacio eliminado correctamente");
    }
}
