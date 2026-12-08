package org.example.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import org.example.model.DAO.*;
import org.example.model.entity.Recambio;
import org.example.model.utils.EstadoReparacion;

import java.sql.SQLException;

public class InicioController {

    @FXML
    private Label lblClientes;

    @FXML
    private Label lblVehiculos;

    @FXML
    private Label lblMecanicos;

    @FXML
    private Label lblRecambios;

    @FXML
    private Label lblPendientes;

    @FXML
    private Label lblEnReparacion;

    @FXML
    private Label lblFinalizadas;

    @FXML
    private TableView<Recambio> tablaStock;

    @FXML
    private TableColumn<Recambio, String> colNombre;

    @FXML
    private TableColumn<Recambio, String> colReferencia;

    @FXML
    private TableColumn<Recambio, Integer> colStock;

    private ClienteDAO clienteDAO = new ClienteDAO();
    private VehiculoDAO vehiculoDAO = new VehiculoDAO();
    private MecanicoDAO mecanicoDAO = new MecanicoDAO();
    private RecambioDAO recambioDAO = new RecambioDAO();
    private ReparacionDAO reparacionDAO = new ReparacionDAO();

    /**
     * Inicializa la pantalla de inicio.
     */
    @FXML
    public void initialize() {

        colNombre.setCellValueFactory(
                new PropertyValueFactory<>("nombre"));

        colReferencia.setCellValueFactory(
                new PropertyValueFactory<>("referencia"));

        colStock.setCellValueFactory(
                new PropertyValueFactory<>("stock"));

        cargarDatos();
    }

    /**
     * Carga los datos generales del taller.
     */
    @FXML
    public void cargarDatos() {

        try {

            lblClientes.setText(String.valueOf(
                    clienteDAO.findAll().size()));

            lblVehiculos.setText(String.valueOf(
                    vehiculoDAO.findAll().size()));

            lblMecanicos.setText(String.valueOf(
                    mecanicoDAO.findAll().size()));

            lblRecambios.setText(String.valueOf(
                    recambioDAO.findAll().size()));

            lblPendientes.setText(String.valueOf(
                    reparacionDAO.findByEstado(
                            EstadoReparacion.PENDIENTE).size()));

            lblEnReparacion.setText(String.valueOf(
                    reparacionDAO.findByEstado(
                            EstadoReparacion.EN_REPARACION).size()));

            lblFinalizadas.setText(String.valueOf(
                    reparacionDAO.findByEstado(
                            EstadoReparacion.FINALIZADA).size()));

            tablaStock.getItems().setAll(
                    recambioDAO.findStockBajo(5));

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }

    /**
     * Muestra un mensaje de error.
     * @param mensaje mensaje que se quiere mostrar
     */
    private void mostrarError(String mensaje) {

        Alert alert = new Alert(Alert.AlertType.ERROR);

        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}