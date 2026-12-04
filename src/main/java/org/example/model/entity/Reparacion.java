
package org.example.model.entity;


import org.example.model.utils.EstadoReparacion;

import java.time.LocalDate;

public class Reparacion {

    private int idReparacion;
    private int idVehiculo;
    private int idMecanico;
    private LocalDate fechaEntrada;
    private LocalDate fechaSalida;
    private String descripcion;
    private EstadoReparacion estado;
    private double costeManoObra;

    // Constructor vacío
    public Reparacion() {
        this.estado = EstadoReparacion.PENDIENTE;
        this.costeManoObra = 0.0;
    }

    // Constructor completo
    public Reparacion(int idReparacion, int idVehiculo,
                      int idMecanico, LocalDate fechaEntrada,
                      LocalDate fechaSalida, String descripcion,
                      EstadoReparacion estado, double costeManoObra) {

        this.idReparacion = idReparacion;
        this.idVehiculo = idVehiculo;
        this.idMecanico = idMecanico;
        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaSalida;
        this.descripcion = descripcion;
        this.estado = estado;
        this.costeManoObra = costeManoObra;
    }

    // Constructor sin ID
    public Reparacion(int idVehiculo, int idMecanico,
                      LocalDate fechaEntrada, LocalDate fechaSalida,
                      String descripcion, EstadoReparacion estado,
                      double costeManoObra) {

        this(0, idVehiculo, idMecanico, fechaEntrada,
                fechaSalida, descripcion, estado, costeManoObra);
    }

    // Getters y setters
    public int getIdReparacion() {
        return idReparacion;
    }

    public void setIdReparacion(int idReparacion) {
        this.idReparacion = idReparacion;
    }

    public int getIdVehiculo() {
        return idVehiculo;
    }

    public void setIdVehiculo(int idVehiculo) {
        this.idVehiculo = idVehiculo;
    }

    public int getIdMecanico() {
        return idMecanico;
    }

    public void setIdMecanico(int idMecanico) {
        this.idMecanico = idMecanico;
    }

    public LocalDate getFechaEntrada() {
        return fechaEntrada;
    }

    public void setFechaEntrada(LocalDate fechaEntrada) {
        this.fechaEntrada = fechaEntrada;
    }

    public LocalDate getFechaSalida() {
        return fechaSalida;
    }

    public void setFechaSalida(LocalDate fechaSalida) {
        this.fechaSalida = fechaSalida;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public EstadoReparacion getEstado() {
        return estado;
    }

    public void setEstado(EstadoReparacion estado) {
        this.estado = estado;
    }

    public double getCosteManoObra() {
        return costeManoObra;
    }

    public void setCosteManoObra(double costeManoObra) {
        this.costeManoObra = costeManoObra;
    }

    @Override
    public String toString() {
        return "Reparacion #" + idReparacion + " - "
                + descripcion + " - " + estado;
    }
}
