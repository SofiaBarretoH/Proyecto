package com.empresa.crudmixto.controller;

import com.empresa.crudmixto.entity.Proyecto;
import com.empresa.crudmixto.service.ProyectoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/proyectos") // <-- prefijo API
public class ProyectoController {

    private final ProyectoService proyectoService;

    public ProyectoController(ProyectoService proyectoService) {
        this.proyectoService = proyectoService;
    }

    @GetMapping
    public List<Proyecto> listar() {
        return proyectoService.listar();
    }

    @PostMapping
    public Proyecto guardar(@RequestBody Proyecto proyecto) {
        return proyectoService.guardar(proyecto);
    }

    @GetMapping("/{id}")
    public Proyecto obtenerPorId(@PathVariable String id) {
        return proyectoService.obtenerPorId(id)
                .orElseThrow(() -> new RuntimeException("Proyecto no encontrado con id: " + id));
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable String id) {
        proyectoService.eliminar(id);
    }
}
