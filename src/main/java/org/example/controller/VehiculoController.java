
package org.example.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.example.model.DAO.ClienteDAO;
import org.example.model.DAO.VehiculoDAO;
import org.example.model.entity.Cliente;
import org.example.model.entity.Vehiculo;

import java.sql.SQLException;

public class VehiculoController {

    @FXML
    private TableView<Vehiculo> tablaVehiculos;

    @FXML
    private TableColumn<Vehiculo, Integer> colId;

    @FXML
    private TableColumn<Vehiculo, String> colMatricula;

    @FXML
    private TableColumn<Vehiculo, String> colMarca;

    @FXML
    private TableColumn<Vehiculo, String> colModelo;

    @FXML
    private TableColumn<Vehiculo, Integer> colKilometraje;

    @FXML
    private TableColumn<Vehiculo, Cliente> colCliente;

    @FXML
    private TextField txtBuscarMatricula;

    @FXML
    private TextField txtBuscarMarca;

    @FXML
    private TextField txtBuscarModelo;

    @FXML
    private TextField txtKmMinimo;

    @FXML
    private TextField txtKmMaximo;

    @FXML
    private TextField txtMatricula;

    @FXML
    private TextField txtMarca;

    @FXML
    private TextField txtModelo;

    @FXML
    private TextField txtKilometraje;

    @FXML
    private ComboBox<Cliente> comboCliente;

    @FXML
    private ComboBox<Cliente> comboBuscarCliente;

    private VehiculoDAO vehiculoDAO = new VehiculoDAO();

    private ClienteDAO clienteDAO = new ClienteDAO();


    /**
     * Metodo que se ejecuta al cargar la pantalla.
     */
    @FXML
    public void initialize() {

        colId.setCellValueFactory(
                new PropertyValueFactory<>("idVehiculo"));

        colMatricula.setCellValueFactory(
                new PropertyValueFactory<>("matricula"));

        colMarca.setCellValueFactory(
                new PropertyValueFactory<>("marca"));

        colModelo.setCellValueFactory(
                new PropertyValueFactory<>("modelo"));

        colKilometraje.setCellValueFactory(
                new PropertyValueFactory<>("kilometraje"));

        colCliente.setCellValueFactory(
                new PropertyValueFactory<>("cliente"));

        cargarClientes();
        cargarVehiculos();
    }


    /**
     * Metodo para cargar los clientes de la BBDD
     * en los ComboBox.
     */
    @FXML
    public void cargarClientes() {

        try {

            comboCliente.getItems().setAll(
                    clienteDAO.findAll());

            comboBuscarCliente.getItems().setAll(
                    comboCliente.getItems());

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }


    /**
     * Metodo para cargar todos los vehiculos.
     */
    @FXML
    public void cargarVehiculos() {

        try {

            tablaVehiculos.getItems().setAll(
                    vehiculoDAO.findAll());

            limpiar();

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }


    /**
     * Metodo para guardar un nuevo vehiculo.
     */
    @FXML
    public void guardar() {

        if (!validarCampos()) {
            return;
        }

        Vehiculo vehiculo = new Vehiculo(
                0,
                comboCliente.getValue(),
                txtMatricula.getText().trim().toUpperCase(),
                txtMarca.getText().trim(),
                txtModelo.getText().trim(),
                Integer.parseInt(txtKilometraje.getText().trim())
        );

        try {

            if (vehiculoDAO.save(vehiculo)) {

                cargarVehiculos();
                mostrarMensaje("Vehiculo guardado correctamente");

            } else {
                mostrarError("No se ha podido guardar el vehiculo");
            }

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }


    /**
     * Metodo para modificar el vehiculo seleccionado.
     */
    @FXML
    public void modificar() {

        Vehiculo seleccionado =
                tablaVehiculos.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            mostrarError("Debes seleccionar un vehiculo");
            return;
        }

        if (!validarCampos()) {
            return;
        }

        Vehiculo vehiculo = new Vehiculo(
                seleccionado.getIdVehiculo(),
                comboCliente.getValue(),
                txtMatricula.getText().trim().toUpperCase(),
                txtMarca.getText().trim(),
                txtModelo.getText().trim(),
                Integer.parseInt(txtKilometraje.getText().trim())
        );

        try {

            if (vehiculoDAO.update(vehiculo)) {

                cargarVehiculos();
                mostrarMensaje("Vehiculo modificado correctamente");

            } else {
                mostrarError("No se ha podido modificar el vehiculo");
            }

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }


    /**
     * Metodo para eliminar el vehiculo seleccionado.
     */
    @FXML
    public void eliminar() {

        Vehiculo vehiculo =
                tablaVehiculos.getSelectionModel().getSelectedItem();

        if (vehiculo == null) {
            mostrarError("Debes seleccionar un vehiculo");
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);

        confirmacion.setTitle("Eliminar vehiculo");
        confirmacion.setHeaderText(null);
        confirmacion.setContentText(
                "¿Seguro que quieres eliminar este vehiculo?");

        if (confirmacion.showAndWait().orElse(ButtonType.CANCEL)
                != ButtonType.OK) {
            return;
        }

        try {

            if (vehiculoDAO.delete(vehiculo)) {

                cargarVehiculos();
                mostrarMensaje("Vehiculo eliminado correctamente");

            } else {
                mostrarError("No se ha podido eliminar el vehiculo");
            }

        } catch (SQLException e) {

            if (e.getErrorCode() == 1451) {
                mostrarError(
                        "No puedes eliminar un vehiculo con reparaciones asociadas");
            } else {
                mostrarError(e.getMessage());
            }
        }
    }


    /**
     * Metodo para mostrar los datos del vehiculo seleccionado.
     */
    @FXML
    public void seleccionarVehiculo() {

        Vehiculo vehiculo =
                tablaVehiculos.getSelectionModel().getSelectedItem();

        if (vehiculo != null) {

            txtMatricula.setText(vehiculo.getMatricula());
            txtMarca.setText(vehiculo.getMarca());
            txtModelo.setText(vehiculo.getModelo());

            txtKilometraje.setText(
                    String.valueOf(vehiculo.getKilometraje()));

            comboCliente.getSelectionModel().clearSelection();

            for (Cliente cliente : comboCliente.getItems()) {

                if (cliente.getIdCliente() ==
                        vehiculo.getCliente().getIdCliente()) {

                    comboCliente.setValue(cliente);
                    break;
                }
            }
        }
    }


    /**
     * Metodo para buscar un vehiculo por su matricula.
     */
    @FXML
    public void buscarPorMatricula() {

        String matricula =
                txtBuscarMatricula.getText().trim().toUpperCase();

        if (matricula.isEmpty()) {
            mostrarError("Introduce una matricula");
            return;
        }

        try {

            Vehiculo vehiculo =
                    vehiculoDAO.findByMatricula(matricula);

            tablaVehiculos.getItems().clear();
            limpiar();

            if (vehiculo != null) {
                tablaVehiculos.getItems().add(vehiculo);
            } else {
                mostrarMensaje("No se ha encontrado el vehiculo");
            }

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }


    /**
     * Metodo para buscar vehiculos por su marca.
     */
    @FXML
    public void buscarPorMarca() {

        try {

            tablaVehiculos.getItems().setAll(
                    vehiculoDAO.findByMarca(
                            txtBuscarMarca.getText().trim()));

            limpiar();

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }


    /**
     * Metodo para obtener los vehiculos de un cliente.
     */
    @FXML
    public void buscarPorCliente() {

        Cliente cliente = comboBuscarCliente.getValue();

        if (cliente == null) {
            mostrarError("Debes seleccionar un cliente");
            return;
        }

        try {

            tablaVehiculos.getItems().setAll(
                    vehiculoDAO.findByCliente(cliente));

            limpiar();

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }


    /**
     * Metodo para buscar vehiculos entre dos kilometrajes.
     */
    @FXML
    public void buscarPorKilometraje() {

        try {

            int minimo = Integer.parseInt(
                    txtKmMinimo.getText().trim());

            int maximo = Integer.parseInt(
                    txtKmMaximo.getText().trim());

            if (minimo < 0 || maximo < minimo) {
                mostrarError("Introduce un intervalo valido");
                return;
            }

            tablaVehiculos.getItems().setAll(
                    vehiculoDAO.findByKilometraje(minimo, maximo));

            limpiar();

        } catch (NumberFormatException e) {
            mostrarError("Introduce kilometrajes validos");

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }


    /**
     * Metodo para buscar vehiculos sin reparaciones.
     */
    @FXML
    public void buscarSinReparaciones() {

        try {

            tablaVehiculos.getItems().setAll(
                    vehiculoDAO.findSinReparaciones());

            limpiar();

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }


    /**
     * Metodo para buscar vehiculos mediante filtros combinados.
     */
    @FXML
    public void buscarPorFiltros() {

        try {

            int minimo = 0;
            int maximo = Integer.MAX_VALUE;

            if (!txtKmMinimo.getText().isBlank()) {
                minimo = Integer.parseInt(
                        txtKmMinimo.getText().trim());
            }

            if (!txtKmMaximo.getText().isBlank()) {
                maximo = Integer.parseInt(
                        txtKmMaximo.getText().trim());
            }

            if (minimo < 0 || maximo < minimo) {
                mostrarError("Introduce un intervalo valido");
                return;
            }

            tablaVehiculos.getItems().setAll(
                    vehiculoDAO.findByFiltros(
                            txtBuscarMarca.getText().trim(),
                            txtBuscarModelo.getText().trim(),
                            minimo,
                            maximo
                    ));

            limpiar();

        } catch (NumberFormatException e) {
            mostrarError("Introduce kilometrajes validos");

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }


    /**
     * Metodo para limpiar el formulario.
     */
    @FXML
    public void limpiar() {

        txtMatricula.clear();
        txtMarca.clear();
        txtModelo.clear();
        txtKilometraje.clear();

        comboCliente.getSelectionModel().clearSelection();
        tablaVehiculos.getSelectionModel().clearSelection();
    }


    /**
     * Metodo para validar los campos del formulario.
     * @return true si los campos son correctos
     */
    private boolean validarCampos() {

        if (txtMatricula.getText().isBlank()
                || txtMarca.getText().isBlank()
                || txtModelo.getText().isBlank()
                || txtKilometraje.getText().isBlank()
                || comboCliente.getValue() == null) {

            mostrarError("Debes rellenar todos los campos");
            return false;
        }

        try {

            int kilometraje = Integer.parseInt(
                    txtKilometraje.getText().trim());

            if (kilometraje < 0) {
                mostrarError("El kilometraje no puede ser negativo");
                return false;
            }

        } catch (NumberFormatException e) {
            mostrarError("El kilometraje debe ser un numero entero");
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
