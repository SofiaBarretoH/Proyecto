package com.empresa.crudmixto.controller;

import com.empresa.crudmixto.entity.Empleado;
import com.empresa.crudmixto.repository.EmpleadoRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/empleados") // <-- aquí solo vistas
public class EmpleadoViewController {

    private final EmpleadoRepository repo;

    public EmpleadoViewController(EmpleadoRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/lista")
    public String listar(Model model) {
        model.addAttribute("empleados", repo.findAll());
        return "empleados"; // busca empleados.html en /templates
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        Empleado empleado = (Empleado) model.asMap().get("empleado");
        if (empleado == null) {
            empleado = new Empleado();
        }
        model.addAttribute("empleado", empleado);
        return "formEmpleado";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Empleado empleado, RedirectAttributes redirectAttributes) {
        try {
            repo.save(empleado);
            return "redirect:/empleados/lista";
        } catch (DataIntegrityViolationException e) {
            redirectAttributes.addFlashAttribute("error", "El email ya está registrado. Por favor, use un email diferente.");
            redirectAttributes.addFlashAttribute("empleado", empleado);
            return "redirect:/empleados/nuevo";
        }
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("empleado", repo.findById(id).orElseThrow());
        return "formEmpleado";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        repo.deleteById(id);
        return "redirect:/empleados/lista";
    }
}
