package org.example.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.beans.property.SimpleDoubleProperty;

import org.example.model.DAO.DetalleReparacionDAO;
import org.example.model.DAO.ReparacionDAO;
import org.example.model.DAO.RecambioDAO;

import org.example.model.entity.DetalleReparacion;
import org.example.model.entity.Reparacion;
import org.example.model.entity.Recambio;

import java.sql.SQLException;

public class DetallerReparacionController {

    @FXML
    private TableView<DetalleReparacion> tablaDetalles;

    @FXML
    private TableColumn<DetalleReparacion, Integer> colReparacion;

    @FXML
    private TableColumn<DetalleReparacion, Integer> colRecambio;

    @FXML
    private TableColumn<DetalleReparacion, Integer> colCantidad;

    @FXML
    private TableColumn<DetalleReparacion, Double> colPrecio;

    @FXML
    private TableColumn<DetalleReparacion, Double> colSubtotal;

    @FXML
    private ComboBox<Reparacion> comboReparacion;

    @FXML
    private ComboBox<Recambio> comboRecambio;

    @FXML
    private ComboBox<Reparacion> comboBuscarReparacion;

    @FXML
    private TextField txtCantidad;

    @FXML
    private TextField txtPrecioUnitario;

    @FXML
    private Label lblSubtotal;

    private DetalleReparacionDAO detalleDAO =
            new DetalleReparacionDAO();

    private ReparacionDAO reparacionDAO =
            new ReparacionDAO();

    private RecambioDAO recambioDAO =
            new RecambioDAO();


    /**
     * Metodo que se ejecuta al cargar la pantalla.
     */
    @FXML
    public void initialize() {

        colReparacion.setCellValueFactory(
                new PropertyValueFactory<>("idReparacion"));

        colRecambio.setCellValueFactory(
                new PropertyValueFactory<>("idRecambio"));

        colCantidad.setCellValueFactory(
                new PropertyValueFactory<>("cantidad"));

        colPrecio.setCellValueFactory(
                new PropertyValueFactory<>("precioUnitario"));

        colSubtotal.setCellValueFactory(datos ->
                new SimpleDoubleProperty(
                        datos.getValue().getCantidad() *
                                datos.getValue().getPrecioUnitario()
                ).asObject());

        cargarCombos();
        cargarDetalles();
    }


    /**
     * Metodo para cargar las reparaciones y los recambios.
     */
    @FXML
    public void cargarCombos() {

        try {

            comboReparacion.getItems().setAll(
                    reparacionDAO.findAll());

            comboBuscarReparacion.getItems().setAll(
                    comboReparacion.getItems());

            comboRecambio.getItems().setAll(
                    recambioDAO.findAll());

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }


    /**
     * Metodo para cargar todos los detalles.
     */
    @FXML
    public void cargarDetalles() {

        try {

            tablaDetalles.getItems().setAll(
                    detalleDAO.findAll());

            limpiar();

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }


    /**
     * Metodo para cargar el precio actual del recambio.
     */
    @FXML
    public void seleccionarRecambio() {

        Recambio recambio = comboRecambio.getValue();

        if (recambio != null) {

            txtPrecioUnitario.setText(
                    String.valueOf(recambio.getPrecio()));

            calcularSubtotal();
        }
    }


    /**
     * Metodo para guardar un nuevo detalle.
     */
    @FXML
    public void guardar() {

        if (tablaDetalles.getSelectionModel()
                .getSelectedItem() != null) {

            mostrarError("Pulsa Limpiar para añadir un nuevo detalle");
            return;
        }

        if (!validarCampos()) {
            return;
        }

        DetalleReparacion detalle = new DetalleReparacion(
                comboReparacion.getValue().getIdReparacion(),
                comboRecambio.getValue().getIdRecambio(),
                Integer.parseInt(txtCantidad.getText().trim()),
                Double.parseDouble(txtPrecioUnitario.getText().trim())
        );

        try {

            if (detalleDAO.save(detalle)) {

                cargarDetalles();
                cargarCombos();

                mostrarMensaje("Detalle guardado correctamente");

            } else {
                mostrarError("No se ha podido guardar el detalle");
            }

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }


    /**
     * Metodo para modificar el detalle seleccionado.
     */
    @FXML
    public void modificar() {

        DetalleReparacion seleccionado =
                tablaDetalles.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            mostrarError("Debes seleccionar un detalle");
            return;
        }

        if (!validarCampos()) {
            return;
        }

        DetalleReparacion detalle = new DetalleReparacion(
                seleccionado.getIdReparacion(),
                seleccionado.getIdRecambio(),
                Integer.parseInt(txtCantidad.getText().trim()),
                Double.parseDouble(txtPrecioUnitario.getText().trim())
        );

        try {

            if (detalleDAO.update(detalle)) {

                cargarDetalles();
                cargarCombos();

                mostrarMensaje("Detalle modificado correctamente");

            } else {
                mostrarError("No se ha podido modificar el detalle");
            }

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }


    /**
     * Metodo para eliminar el detalle seleccionado.
     */
    @FXML
    public void eliminar() {

        DetalleReparacion detalle =
                tablaDetalles.getSelectionModel().getSelectedItem();

        if (detalle == null) {
            mostrarError("Debes seleccionar un detalle");
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);

        confirmacion.setTitle("Eliminar detalle");
        confirmacion.setHeaderText(null);
        confirmacion.setContentText(
                "¿Seguro que quieres eliminar este detalle?");

        if (confirmacion.showAndWait()
                .orElse(ButtonType.CANCEL) != ButtonType.OK) {
            return;
        }

        try {

            if (detalleDAO.delete(detalle.getIdReparacion(),
                    detalle.getIdRecambio())) {

                cargarDetalles();
                cargarCombos();

                mostrarMensaje("Detalle eliminado correctamente");

            } else {
                mostrarError("No se ha podido eliminar el detalle");
            }

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }


    /**
     * Metodo para cargar los datos del detalle seleccionado.
     */
    @FXML
    public void seleccionarDetalle() {

        DetalleReparacion detalle =
                tablaDetalles.getSelectionModel().getSelectedItem();

        if (detalle != null) {

            for (Reparacion reparacion : comboReparacion.getItems()) {

                if (reparacion.getIdReparacion() ==
                        detalle.getIdReparacion()) {

                    comboReparacion.setValue(reparacion);
                    break;
                }
            }

            for (Recambio recambio : comboRecambio.getItems()) {

                if (recambio.getIdRecambio() ==
                        detalle.getIdRecambio()) {

                    comboRecambio.setValue(recambio);
                    break;
                }
            }

            txtCantidad.setText(
                    String.valueOf(detalle.getCantidad()));

            txtPrecioUnitario.setText(
                    String.valueOf(detalle.getPrecioUnitario()));

            comboReparacion.setDisable(true);
            comboRecambio.setDisable(true);

            calcularSubtotal();
        }
    }


    /**
     * Metodo para buscar los detalles de una reparacion.
     */
    @FXML
    public void buscarPorReparacion() {

        Reparacion reparacion = comboBuscarReparacion.getValue();

        if (reparacion == null) {
            mostrarError("Debes seleccionar una reparacion");
            return;
        }

        try {

            tablaDetalles.getItems().setAll(
                    detalleDAO.findByReparacion(
                            reparacion.getIdReparacion()));

            limpiar();

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }


    /**
     * Metodo para calcular el subtotal del detalle.
     */
    @FXML
    public void calcularSubtotal() {

        try {

            int cantidad = Integer.parseInt(
                    txtCantidad.getText().trim());

            double precio = Double.parseDouble(
                    txtPrecioUnitario.getText().trim());

            if (cantidad <= 0 || precio < 0
                    || !Double.isFinite(precio)) {

                lblSubtotal.setText("-");
                return;
            }

            double subtotal = cantidad * precio;

            lblSubtotal.setText(
                    String.format("%.2f euros", subtotal));

        } catch (NumberFormatException e) {
            lblSubtotal.setText("-");
        }
    }


    /**
     * Metodo para limpiar el formulario.
     */
    @FXML
    public void limpiar() {

        comboReparacion.setDisable(false);
        comboRecambio.setDisable(false);

        comboReparacion.setValue(null);
        comboRecambio.setValue(null);

        txtCantidad.clear();
        txtPrecioUnitario.clear();

        lblSubtotal.setText("-");

        tablaDetalles.getSelectionModel().clearSelection();
    }


    /**
     * Metodo para validar los campos del formulario.
     */
    private boolean validarCampos() {

        if (comboReparacion.getValue() == null
                || comboRecambio.getValue() == null
                || txtCantidad.getText().isBlank()
                || txtPrecioUnitario.getText().isBlank()) {

            mostrarError("Debes rellenar todos los campos");
            return false;
        }

        try {

            int cantidad = Integer.parseInt(
                    txtCantidad.getText().trim());

            double precio = Double.parseDouble(
                    txtPrecioUnitario.getText().trim());

            if (cantidad <= 0) {

                mostrarError("La cantidad debe ser mayor que cero");
                return false;
            }

            if (precio < 0 || !Double.isFinite(precio)) {

                mostrarError("Introduce un precio valido");
                return false;
            }

        } catch (NumberFormatException e) {

            mostrarError("Introduce valores numericos validos");
            return false;
        }

        return true;
    }


    /**
     * Metodo para mostrar mensajes informativos.
     */
    private void mostrarMensaje(String mensaje) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle("Informacion");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }


    /**
     * Metodo para mostrar mensajes de error.
     */
    private void mostrarError(String mensaje) {

        Alert alert = new Alert(Alert.AlertType.ERROR);

        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}