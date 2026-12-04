package org.example.model.entity;

public class Vehiculo {

    private int idVehiculo;
    private Cliente cliente;
    private String matricula;
    private String marca;
    private String modelo;
    private int kilometraje;

    public Vehiculo() {
    }

    public Vehiculo(int idVehiculo, Cliente cliente, String matricula, String marca, String modelo, int kilometraje) {
        this.idVehiculo = idVehiculo;
        this.cliente = cliente;
        this.matricula = matricula;
        this.marca = marca;
        this.modelo = modelo;
        this.kilometraje = kilometraje;
    }

    public Vehiculo(Cliente cliente, String matricula, String marca, String modelo, int kilometraje) {
        this(0, cliente, matricula, marca, modelo, kilometraje);
    }

    public int getIdVehiculo() {
        return idVehiculo;
    }

    public void setIdVehiculo(int idVehiculo) {
        this.idVehiculo = idVehiculo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getKilometraje() {
        return kilometraje;
    }

    public void setKilometraje(int kilometraje) {
        this.kilometraje = kilometraje;
    }

    @Override
    public String toString() {
        return marca + " " + modelo + " (" + matricula + ")";
    }
}