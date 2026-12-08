
package org.example.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.example.model.DAO.RecambioDAO;
import org.example.model.entity.Recambio;

import java.sql.SQLException;

public class RecambioController {

    @FXML
    private TableView<Recambio> tablaRecambios;

    @FXML
    private TableColumn<Recambio, Integer> colId;

    @FXML
    private TableColumn<Recambio, String> colNombre;

    @FXML
    private TableColumn<Recambio, String> colReferencia;

    @FXML
    private TableColumn<Recambio, Double> colPrecio;

    @FXML
    private TableColumn<Recambio, Integer> colStock;

    @FXML
    private TextField txtBuscar;

    @FXML
    private TextField txtStockMaximo;

    @FXML
    private TextField txtPrecioMinimo;

    @FXML
    private TextField txtPrecioMaximo;

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtReferencia;

    @FXML
    private TextField txtPrecio;

    @FXML
    private TextField txtStock;

    @FXML
    private TextField txtMarcaVehiculo;

    private RecambioDAO recambioDAO = new RecambioDAO();


    /**
     * Metodo para buscar recambios utilizados
     * en vehiculos de una determinada marca.
     */
    @FXML
    public void buscarPorMarcaVehiculo() {

        try {

            tablaRecambios.getItems().setAll(
                    recambioDAO.findByMarcaVehiculo(
                            txtMarcaVehiculo.getText().trim()));

            limpiar();

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }

    /**
     * Metodo que se ejecuta al cargar la pantalla.
     */
    @FXML
    public void initialize() {

        colId.setCellValueFactory(
                new PropertyValueFactory<>("idRecambio"));

        colNombre.setCellValueFactory(
                new PropertyValueFactory<>("nombre"));

        colReferencia.setCellValueFactory(
                new PropertyValueFactory<>("referencia"));

        colPrecio.setCellValueFactory(
                new PropertyValueFactory<>("precio"));

        colStock.setCellValueFactory(
                new PropertyValueFactory<>("stock"));

        cargarRecambios();
    }


    /**
     * Metodo para mostrar todos los recambios en la tabla.
     */
    @FXML
    public void cargarRecambios() {

        try {

            tablaRecambios.getItems().setAll(
                    recambioDAO.findAll());

            limpiar();

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }


    /**
     * Metodo para guardar un nuevo recambio.
     */
    @FXML
    public void guardar() {

        if (!validarCampos()) {
            return;
        }

        Recambio recambio = new Recambio(
                0,
                txtNombre.getText().trim(),
                txtReferencia.getText().trim(),
                Double.parseDouble(txtPrecio.getText().trim()),
                Integer.parseInt(txtStock.getText().trim())
        );

        try {

            if (recambioDAO.save(recambio)) {

                cargarRecambios();
                mostrarMensaje("Recambio guardado correctamente");

            } else {
                mostrarError("No se ha podido guardar el recambio");
            }

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }


    /**
     * Metodo para modificar el recambio seleccionado.
     */
    @FXML
    public void modificar() {

        Recambio seleccionado =
                tablaRecambios.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            mostrarError("Debes seleccionar un recambio");
            return;
        }

        if (!validarCampos()) {
            return;
        }

        Recambio recambio = new Recambio(
                seleccionado.getIdRecambio(),
                txtNombre.getText().trim(),
                txtReferencia.getText().trim(),
                Double.parseDouble(txtPrecio.getText().trim()),
                Integer.parseInt(txtStock.getText().trim())
        );

        try {

            if (recambioDAO.update(recambio)) {

                cargarRecambios();
                mostrarMensaje("Recambio modificado correctamente");

            } else {
                mostrarError("No se ha podido modificar el recambio");
            }

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }


    /**
     * Metodo para eliminar el recambio seleccionado.
     */
    @FXML
    public void eliminar() {

        Recambio recambio =
                tablaRecambios.getSelectionModel().getSelectedItem();

        if (recambio == null) {
            mostrarError("Debes seleccionar un recambio");
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);

        confirmacion.setTitle("Eliminar recambio");
        confirmacion.setHeaderText(null);
        confirmacion.setContentText(
                "¿Seguro que quieres eliminar este recambio?");

        if (confirmacion.showAndWait().orElse(ButtonType.CANCEL)
                != ButtonType.OK) {
            return;
        }

        try {

            if (recambioDAO.delete(recambio)) {

                cargarRecambios();
                mostrarMensaje("Recambio eliminado correctamente");

            } else {
                mostrarError("No se ha podido eliminar el recambio");
            }

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }


    /**
     * Metodo para cargar los datos del recambio seleccionado
     * en los campos del formulario.
     */
    @FXML
    public void seleccionarRecambio() {

        Recambio recambio =
                tablaRecambios.getSelectionModel().getSelectedItem();

        if (recambio != null) {

            txtNombre.setText(recambio.getNombre());
            txtReferencia.setText(recambio.getReferencia());

            txtPrecio.setText(
                    String.valueOf(recambio.getPrecio()));

            txtStock.setText(
                    String.valueOf(recambio.getStock()));
        }
    }


    /**
     * Metodo para buscar recambios por nombre o referencia.
     */
    @FXML
    public void buscar() {

        try {

            tablaRecambios.getItems().setAll(
                    recambioDAO.findByTexto(
                            txtBuscar.getText().trim()));

            limpiar();

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }


    /**
     * Metodo para buscar recambios con stock bajo.
     */
    @FXML
    public void buscarStockBajo() {

        try {

            int stockMaximo =
                    Integer.parseInt(txtStockMaximo.getText().trim());

            if (stockMaximo < 0) {
                mostrarError("El stock no puede ser negativo");
                return;
            }

            tablaRecambios.getItems().setAll(
                    recambioDAO.findStockBajo(stockMaximo));

            limpiar();

        } catch (NumberFormatException e) {
            mostrarError("Introduce un numero entero para el stock");

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }


    /**
     * Metodo para buscar recambios entre dos precios.
     */
    @FXML
    public void buscarPorPrecio() {

        try {

            double minimo =
                    Double.parseDouble(txtPrecioMinimo.getText().trim());

            double maximo =
                    Double.parseDouble(txtPrecioMaximo.getText().trim());

            if (!Double.isFinite(minimo)
                    || !Double.isFinite(maximo)
                    || minimo < 0 || maximo < minimo) {

                mostrarError("El intervalo de precios no es valido");
                return;
            }

            tablaRecambios.getItems().setAll(
                    recambioDAO.findByPrecio(minimo, maximo));

            limpiar();

        } catch (NumberFormatException e) {
            mostrarError("Introduce precios validos");

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }


    /**
     * Metodo para mostrar los recambios mas utilizados.
     */
    @FXML
    public void buscarMasUtilizados() {

        try {

            tablaRecambios.getItems().setAll(
                    recambioDAO.findMasUtilizados());

            limpiar();

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }


    /**
     * Metodo para mostrar los recambios nunca utilizados.
     */
    @FXML
    public void buscarNuncaUtilizados() {

        try {

            tablaRecambios.getItems().setAll(
                    recambioDAO.findNuncaUtilizados());

            limpiar();

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }


    /**
     * Metodo para limpiar los campos del formulario.
     */
    @FXML
    public void limpiar() {

        txtNombre.clear();
        txtReferencia.clear();
        txtPrecio.clear();
        txtStock.clear();

        tablaRecambios.getSelectionModel().clearSelection();
    }


    /**
     * Metodo para comprobar que los campos son correctos.
     * @return true si los campos son validos
     */
    private boolean validarCampos() {

        if (txtNombre.getText().isBlank()
                || txtReferencia.getText().isBlank()
                || txtPrecio.getText().isBlank()
                || txtStock.getText().isBlank()) {

            mostrarError("Debes rellenar todos los campos");
            return false;
        }

        try {

            double precio =
                    Double.parseDouble(txtPrecio.getText().trim());

            int stock =
                    Integer.parseInt(txtStock.getText().trim());

            if (!Double.isFinite(precio)
                    || precio < 0 || stock < 0) {

                mostrarError("El precio y el stock deben ser validos");
                return false;
            }

        } catch (NumberFormatException e) {

            mostrarError("El precio y el stock deben ser numericos");
            return false;
        }

        return true;
    }


    /**
     * Metodo para mostrar mensajes informativos.
     * @param mensaje mensaje que queremos mostrar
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
     * @param mensaje mensaje que queremos mostrar
     */
    private void mostrarError(String mensaje) {

        Alert alert = new Alert(Alert.AlertType.ERROR);

        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
