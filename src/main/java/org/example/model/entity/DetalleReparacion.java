package org.example.model.entity;


public class DetalleReparacion {

    private int idReparacion;
    private int idRecambio;
    private int cantidad;
    private double precioUnitario;

    public DetalleReparacion() {
    }

    public DetalleReparacion(int idReparacion, int idRecambio,
                             int cantidad, double precioUnitario) {
        this.idReparacion = idReparacion;
        this.idRecambio = idRecambio;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }

    public int getIdReparacion() {
        return idReparacion;
    }

    public void setIdReparacion(int idReparacion) {
        this.idReparacion = idReparacion;
    }

    public int getIdRecambio() {
        return idRecambio;
    }

    public void setIdRecambio(int idRecambio) {
        this.idRecambio = idRecambio;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public double getSubtotal() {
        return precioUnitario * cantidad;
    }

    @Override
    public String toString() {
        return "Reparacion #" + idReparacion
                + " - Recambio #" + idRecambio
                + " - Cantidad: " + cantidad;
    }
}
