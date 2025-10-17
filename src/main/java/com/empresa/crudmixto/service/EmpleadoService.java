package com.empresa.crudmixto.service;

import com.empresa.crudmixto.entity.Empleado;
import com.empresa.crudmixto.repository.EmpleadoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmpleadoService {

    private final EmpleadoRepository empleadoRepository;

    public EmpleadoService(EmpleadoRepository empleadoRepository) {
        this.empleadoRepository = empleadoRepository;
    }

    // Método que espera el controller: listar todos
    public List<Empleado> listar() {
        return empleadoRepository.findAll();
    }

    // Método que espera el controller: guardar (crea o actualiza)
    public Empleado guardar(Empleado empleado) {
        if (empleado.getId() == null) { // Crear
            if (empleadoRepository.existsByEmail(empleado.getEmail())) {
                throw new IllegalArgumentException("El email ya está en uso: " + empleado.getEmail());
            }
            return empleadoRepository.save(empleado);
        } else { // Actualizar
            return empleadoRepository.findById(empleado.getId()).map(emp -> {
                emp.setNombre(empleado.getNombre());
                emp.setCargo(empleado.getCargo());
                emp.setSalario(empleado.getSalario());
                // Validar email si cambió
                if (!emp.getEmail().equals(empleado.getEmail()) &&
                        empleadoRepository.existsByEmail(empleado.getEmail())) {
                    throw new IllegalArgumentException("El email ya está en uso: " + empleado.getEmail());
                }
                emp.setEmail(empleado.getEmail());
                return empleadoRepository.save(emp);
            }).orElseThrow(() -> new IllegalArgumentException("Empleado no encontrado con ID: " + empleado.getId()));
        }
    }

    // Método que espera el controller: obtener por id
    public Optional<Empleado> obtenerPorId(Long id) {
        return empleadoRepository.findById(id);
    }

    // Método que espera el controller: eliminar
    public void eliminar(Long id) {
        empleadoRepository.deleteById(id);
    }

    // Métodos adicionales útiles
    public List<Empleado> buscarPorNombre(String nombre) {
        return empleadoRepository.findByNombreContainingIgnoreCase(nombre);
    }

    public List<Empleado> buscarPorCargo(String cargo) {
        return empleadoRepository.findByCargoContainingIgnoreCase(cargo);
    }
}
