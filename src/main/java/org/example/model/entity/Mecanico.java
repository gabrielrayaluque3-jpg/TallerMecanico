package org.example.model.entity;

public class Mecanico {

    private int idMecanico;
    private String nombre;
    private String apellidos;
    private String especialidad;

    public Mecanico() {
    }

    public Mecanico(int idMecanico, String nombre, String apellidos, String especialidad) {
        this.idMecanico = idMecanico;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.especialidad = especialidad;
    }

    public Mecanico(String nombre, String apellidos, String especialidad) {
        this(0, nombre, apellidos, especialidad);
    }

    public int getIdMecanico() {
        return idMecanico;
    }

    public void setIdMecanico(int idMecanico) {
        this.idMecanico = idMecanico;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    @Override
    public String toString() {
        return nombre + " " + apellidos + " (" + especialidad + ")";
    }
}