package org.example.model.entity;




public class Recambio {

    private int idRecambio;
    private String nombre;
    private String referencia;
    private double precio;
    private int stock;

    public Recambio() {
    }

    public Recambio(int idRecambio, String nombre,
                    String referencia, double precio, int stock) {
        this.idRecambio = idRecambio;
        this.nombre = nombre;
        this.referencia = referencia;
        this.precio = precio;
        this.stock = stock;
    }

    public Recambio(String nombre, String referencia,
                    double precio, int stock) {
        this(0, nombre, referencia, precio, stock);
    }

    public int getIdRecambio() {
        return idRecambio;
    }

    public void setIdRecambio(int idRecambio) {
        this.idRecambio = idRecambio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getReferencia() {
        return referencia;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    @Override
    public String toString() {
        return referencia + " - " + nombre;
    }
}
