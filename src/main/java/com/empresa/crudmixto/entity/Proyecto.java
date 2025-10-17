package com.empresa.crudmixto.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.List;

@Document(collection = "proyectos") // se asocia con la colección "proyectos" en MongoDB
public class Proyecto {

    @Id
    private String id;

    private String nombre;
    private String descripcion;
    private Long empleadoId; // referencia al empleado en MySQL

    private List<Tarea> tareas;

    public Proyecto() {
    this.tareas = new java.util.ArrayList<>();
    }

    // Getters y Setters del Proyecto
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public Long getEmpleadoId() { return empleadoId; }
    public void setEmpleadoId(Long empleadoId) { this.empleadoId = empleadoId; }

    public List<Tarea> getTareas() { return tareas; }
    public void setTareas(List<Tarea> tareas) { this.tareas = tareas; }
}
