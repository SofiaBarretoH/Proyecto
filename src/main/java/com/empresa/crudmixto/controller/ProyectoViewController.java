package com.empresa.crudmixto.controller;

import com.empresa.crudmixto.entity.Proyecto;
import com.empresa.crudmixto.repository.ProyectoRepository;

import java.util.ArrayList;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/proyectos") // <-- prefijo para vistas
public class ProyectoViewController {

    private final ProyectoRepository repo;

    public ProyectoViewController(ProyectoRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/lista")
    public String listar(Model model) {
        model.addAttribute("proyectos", repo.findAll());
        return "proyectos"; // busca proyectos.html
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("proyecto", new Proyecto());
        return "formProyecto";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Proyecto proyecto) {
        repo.save(proyecto);
        return "redirect:/proyectos/lista";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable String id, Model model) {
        Proyecto proyecto = repo.findById(id).orElseThrow();
        if (proyecto.getTareas() == null) {
            proyecto.setTareas(new ArrayList<>());
        }
        model.addAttribute("proyecto", proyecto);
        return "formProyecto";
    }


    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable String id) {
        repo.deleteById(id);
        return "redirect:/proyectos/lista";
    }
}
