package com.empresa.crudmixto.service;

import com.empresa.crudmixto.entity.Proyecto;
import com.empresa.crudmixto.entity.Tarea;
import com.empresa.crudmixto.repository.ProyectoRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProyectoService {

    private final ProyectoRepository proyectoRepository;

    public ProyectoService(ProyectoRepository proyectoRepository) {
        this.proyectoRepository = proyectoRepository;
    }

    // Método que espera el controller: listar todos los proyectos
    public List<Proyecto> listar() {
        return proyectoRepository.findAll();
    }

    // Método que espera el controller: guardar (crea o actualiza)
    public Proyecto guardar(Proyecto proyecto) {
        if (proyecto.getId() == null || proyecto.getId().isEmpty()) {
            return proyectoRepository.save(proyecto);
        } else {
            return proyectoRepository.findById(proyecto.getId()).map(p -> {
                p.setNombre(proyecto.getNombre());
                p.setDescripcion(proyecto.getDescripcion());
                p.setEmpleadoId(proyecto.getEmpleadoId());
                p.setTareas(proyecto.getTareas());
                return proyectoRepository.save(p);
            }).orElseThrow(() -> new IllegalArgumentException("Proyecto no encontrado con ID: " + proyecto.getId()));
        }
    }

    // Obtener por id (controller espera este nombre)
    public Optional<Proyecto> obtenerPorId(String id) {
        return proyectoRepository.findById(id);
    }

    // Eliminar por id (controller espera este nombre)
    public void eliminar(String id) {
        proyectoRepository.deleteById(id);
    }

    // Listar proyectos por empleadoId
    public List<Proyecto> listarPorEmpleado(Long empleadoId) {
        return proyectoRepository.findByEmpleadoId(empleadoId);
    }

    // Agregar tarea a un proyecto
    public Proyecto agregarTarea(String proyectoId, Tarea nuevaTarea) {
        Proyecto proyecto = proyectoRepository.findById(proyectoId)
                .orElseThrow(() -> new IllegalArgumentException("Proyecto no encontrado con ID: " + proyectoId));
        if (proyecto.getTareas() == null) {
            proyecto.setTareas(new ArrayList<>());
        }
        proyecto.getTareas().add(nuevaTarea);
        return proyectoRepository.save(proyecto);
    }
}
