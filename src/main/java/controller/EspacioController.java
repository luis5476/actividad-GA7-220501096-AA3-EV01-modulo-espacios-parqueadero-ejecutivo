package com.parqueadero.parqueadero.controller;

import com.parqueadero.parqueadero.entity.Espacio;
import com.parqueadero.parqueadero.repository.EspacioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/espacios")
public class EspacioController {

    @Autowired
    private EspacioRepository espacioRepository;

    // 🔍 LISTAR TODOS
    @GetMapping
    public List<Espacio> listar() {
        return espacioRepository.findAll();
    }

    // 💾 GUARDAR
    @PostMapping
    public Espacio guardar(@RequestBody Espacio espacio) {
        return espacioRepository.save(espacio);
    }

}
