package org.example.model.entity;

import org.example.model.utils.EstadoReparacion;

import java.time.LocalDate;

public class Reparacion {

    private int idReparacion;
    private Vehiculo vehiculo;
    private Mecanico mecanico;
    private LocalDate fechaEntrada;
    private LocalDate fechaSalida;
    private String descripcion;
    private EstadoReparacion estado;
    private double costeManoObra;

    public Reparacion() {
        this.estado = EstadoReparacion.PENDIENTE;
        this.costeManoObra = 0.0;
    }

    public Reparacion(int idReparacion, Vehiculo vehiculo,
                      Mecanico mecanico, LocalDate fechaEntrada,
                      LocalDate fechaSalida, String descripcion,
                      EstadoReparacion estado, double costeManoObra) {

        this.idReparacion = idReparacion;
        this.vehiculo = vehiculo;
        this.mecanico = mecanico;
        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaSalida;
        this.descripcion = descripcion;
        this.estado = estado;
        this.costeManoObra = costeManoObra;
    }

    public Reparacion(Vehiculo vehiculo, Mecanico mecanico,
                      LocalDate fechaEntrada, LocalDate fechaSalida,
                      String descripcion, EstadoReparacion estado,
                      double costeManoObra) {

        this(0, vehiculo, mecanico, fechaEntrada,
                fechaSalida, descripcion, estado, costeManoObra);
    }

    public int getIdReparacion() {
        return idReparacion;
    }

    public void setIdReparacion(int idReparacion) {
        this.idReparacion = idReparacion;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    public Mecanico getMecanico() {
        return mecanico;
    }

    public void setMecanico(Mecanico mecanico) {
        this.mecanico = mecanico;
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