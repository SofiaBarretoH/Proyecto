package com.empresa.crudmixto.repository;

import com.empresa.crudmixto.entity.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {

    // Validar que no se repita el email
    boolean existsByEmail(String email);

    // Búsqueda por nombre o cargo (parcial o exacto)
    List<Empleado> findByNombreContainingIgnoreCase(String nombre);
    List<Empleado> findByCargoContainingIgnoreCase(String cargo);
}
