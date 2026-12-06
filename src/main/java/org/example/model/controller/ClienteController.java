
package org.example.model.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.example.model.DAO.ClienteDAO;
import org.example.model.entity.Cliente;

import java.sql.SQLException;

public class ClienteController {

    @FXML
    private TableView<Cliente> tablaClientes;

    @FXML
    private TableColumn<Cliente, Integer> colId;

    @FXML
    private TableColumn<Cliente, String> colDni;

    @FXML
    private TableColumn<Cliente, String> colNombre;

    @FXML
    private TableColumn<Cliente, String> colApellidos;

    @FXML
    private TableColumn<Cliente, String> colTelefono;

    @FXML
    private TableColumn<Cliente, String> colEmail;

    @FXML
    private TextField txtBuscar;

    @FXML
    private TextField txtDni;

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtApellidos;

    @FXML
    private TextField txtTelefono;

    @FXML
    private TextField txtEmail;

    private ClienteDAO clienteDAO = new ClienteDAO();


    /**
     * Metodo que se ejecuta al cargar la pantalla.
     */
    @FXML
    public void initialize() {

        colId.setCellValueFactory(
                new PropertyValueFactory<>("idCliente"));

        colDni.setCellValueFactory(
                new PropertyValueFactory<>("dni"));

        colNombre.setCellValueFactory(
                new PropertyValueFactory<>("nombre"));

        colApellidos.setCellValueFactory(
                new PropertyValueFactory<>("apellidos"));

        colTelefono.setCellValueFactory(
                new PropertyValueFactory<>("telefono"));

        colEmail.setCellValueFactory(
                new PropertyValueFactory<>("email"));

        cargarClientes();
    }


    /**
     * Metodo para mostrar todos los clientes en la tabla.
     */
    @FXML
    public void cargarClientes() {

        try {

            tablaClientes.getItems().setAll(clienteDAO.findAll());
            limpiar();

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }


    /**
     * Metodo para guardar un nuevo cliente.
     */
    @FXML
    public void guardar() {

        if (!validarCampos()) {
            return;
        }

        Cliente cliente = new Cliente(
                0,
                txtDni.getText().trim(),
                txtNombre.getText().trim(),
                txtApellidos.getText().trim(),
                txtTelefono.getText().trim(),
                txtEmail.getText().trim()
        );

        try {

            if (clienteDAO.save(cliente)) {

                cargarClientes();
                mostrarMensaje("Cliente guardado correctamente");

            } else {
                mostrarError("No se ha podido guardar el cliente");
            }

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }


    /**
     * Metodo para modificar el cliente seleccionado.
     */
    @FXML
    public void modificar() {

        Cliente seleccionado =
                tablaClientes.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            mostrarError("Debes seleccionar un cliente");
            return;
        }

        if (!validarCampos()) {
            return;
        }

        Cliente cliente = new Cliente(
                seleccionado.getIdCliente(),
                txtDni.getText().trim(),
                txtNombre.getText().trim(),
                txtApellidos.getText().trim(),
                txtTelefono.getText().trim(),
                txtEmail.getText().trim()
        );

        try {

            if (clienteDAO.update(cliente)) {

                cargarClientes();
                mostrarMensaje("Cliente modificado correctamente");

            } else {
                mostrarError("No se ha podido modificar el cliente");
            }

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }


    /**
     * Metodo para eliminar el cliente seleccionado.
     */
    @FXML
    public void eliminar() {

        Cliente cliente =
                tablaClientes.getSelectionModel().getSelectedItem();

        if (cliente == null) {
            mostrarError("Debes seleccionar un cliente");
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Eliminar cliente");
        confirmacion.setHeaderText(null);
        confirmacion.setContentText(
                "¿Seguro que quieres eliminar este cliente?");

        if (confirmacion.showAndWait().orElse(ButtonType.CANCEL)
                != ButtonType.OK) {
            return;
        }

        try {

            if (clienteDAO.delete(cliente.getIdCliente())) {

                cargarClientes();
                mostrarMensaje("Cliente eliminado correctamente");

            } else {
                mostrarError("No se ha podido eliminar el cliente");
            }

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }


    /**
     * Metodo para cargar los datos del cliente seleccionado
     * en los campos del formulario.
     */
    @FXML
    public void seleccionarCliente() {

        Cliente cliente =
                tablaClientes.getSelectionModel().getSelectedItem();

        if (cliente != null) {

            txtDni.setText(cliente.getDni());
            txtNombre.setText(cliente.getNombre());
            txtApellidos.setText(cliente.getApellidos());
            txtTelefono.setText(cliente.getTelefono());
            txtEmail.setText(cliente.getEmail());
        }
    }


    /**
     * Metodo para buscar clientes por texto.
     */
    @FXML
    public void buscar() {

        try {

            tablaClientes.getItems().setAll(
                    clienteDAO.findByTexto(txtBuscar.getText().trim()));

            limpiar();

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }


    /**
     * Metodo para buscar un cliente por la matricula
     * de su vehiculo.
     */
    @FXML
    public void buscarPorMatricula() {

        String matricula = txtBuscar.getText().trim();

        if (matricula.isEmpty()) {
            mostrarError("Introduce una matricula en el buscador");
            return;
        }

        try {

            Cliente cliente = clienteDAO.findByMatricula(matricula);

            tablaClientes.getItems().clear();
            limpiar();

            if (cliente != null) {
                tablaClientes.getItems().add(cliente);
            } else {
                mostrarMensaje("No se ha encontrado ningun cliente");
            }

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }


    /**
     * Metodo para mostrar los clientes con varios vehiculos.
     */
    @FXML
    public void buscarConVariosVehiculos() {

        try {

            tablaClientes.getItems().setAll(
                    clienteDAO.findConVariosVehiculos());

            limpiar();

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }


    /**
     * Metodo para mostrar los clientes sin vehiculos.
     */
    @FXML
    public void buscarSinVehiculos() {

        try {

            tablaClientes.getItems().setAll(
                    clienteDAO.findSinVehiculos());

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

        txtDni.clear();
        txtNombre.clear();
        txtApellidos.clear();
        txtTelefono.clear();
        txtEmail.clear();

        tablaClientes.getSelectionModel().clearSelection();
    }


    /**
     * Metodo para comprobar los campos obligatorios.
     * @return true si los campos son correctos
     */
    private boolean validarCampos() {

        if (txtDni.getText().isBlank()
                || txtNombre.getText().isBlank()
                || txtApellidos.getText().isBlank()
                || txtTelefono.getText().isBlank()) {

            mostrarError("Debes rellenar los campos obligatorios");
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
     * @param mensaje mensaje de error
     */
    private void mostrarError(String mensaje) {

        Alert alert = new Alert(Alert.AlertType.ERROR);

        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
