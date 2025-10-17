package com.empresa.crudmixto.entity;

public class Tarea {
    private String titulo;
    private String estado;

    public Tarea() {} // necesario para Spring Data

    public Tarea(String titulo, String estado) {
        this.titulo = titulo;
        this.estado = estado;
    }

    // Getters y Setters
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}