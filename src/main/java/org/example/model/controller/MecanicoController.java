
package org.example.model.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.example.model.DAO.MecanicoDAO;
import org.example.model.entity.Mecanico;
import org.example.model.utils.EstadoReparacion;

import java.sql.SQLException;

public class MecanicoController {

    @FXML
    private TableView<Mecanico> tablaMecanicos;

    @FXML
    private TableColumn<Mecanico, Integer> colId;

    @FXML
    private TableColumn<Mecanico, String> colNombre;

    @FXML
    private TableColumn<Mecanico, String> colApellidos;

    @FXML
    private TableColumn<Mecanico, String> colEspecialidad;

    @FXML
    private TextField txtBuscar;

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtApellidos;

    @FXML
    private TextField txtEspecialidad;

    @FXML
    private ComboBox<EstadoReparacion> cmbEstado;

    private MecanicoDAO mecanicoDAO = new MecanicoDAO();


    /**
     * Metodo que se ejecuta al cargar la pantalla.
     */
    @FXML
    public void initialize() {

        colId.setCellValueFactory(
                new PropertyValueFactory<>("idMecanico"));

        colNombre.setCellValueFactory(
                new PropertyValueFactory<>("nombre"));

        colApellidos.setCellValueFactory(
                new PropertyValueFactory<>("apellidos"));

        colEspecialidad.setCellValueFactory(
                new PropertyValueFactory<>("especialidad"));

        cmbEstado.getItems().setAll(EstadoReparacion.values());

        cargarMecanicos();
    }


    /**
     * Metodo para mostrar todos los mecanicos.
     */
    @FXML
    public void cargarMecanicos() {

        try {

            tablaMecanicos.getItems().setAll(mecanicoDAO.findAll());
            limpiar();

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }


    /**
     * Metodo para guardar un nuevo mecanico.
     */
    @FXML
    public void guardar() {

        if (!validarCampos()) {
            return;
        }

        Mecanico mecanico = new Mecanico(
                0,
                txtNombre.getText().trim(),
                txtApellidos.getText().trim(),
                txtEspecialidad.getText().trim()
        );

        try {

            if (mecanicoDAO.save(mecanico)) {

                cargarMecanicos();
                mostrarMensaje("Mecanico guardado correctamente");

            } else {
                mostrarError("No se ha podido guardar el mecanico");
            }

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }


    /**
     * Metodo para modificar el mecanico seleccionado.
     */
    @FXML
    public void modificar() {

        Mecanico seleccionado =
                tablaMecanicos.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            mostrarError("Debes seleccionar un mecanico");
            return;
        }

        if (!validarCampos()) {
            return;
        }

        Mecanico mecanico = new Mecanico(
                seleccionado.getIdMecanico(),
                txtNombre.getText().trim(),
                txtApellidos.getText().trim(),
                txtEspecialidad.getText().trim()
        );

        try {

            if (mecanicoDAO.update(mecanico)) {

                cargarMecanicos();
                mostrarMensaje("Mecanico modificado correctamente");

            } else {
                mostrarError("No se ha podido modificar el mecanico");
            }

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }


    /**
     * Metodo para eliminar el mecanico seleccionado.
     */
    @FXML
    public void eliminar() {

        Mecanico mecanico =
                tablaMecanicos.getSelectionModel().getSelectedItem();

        if (mecanico == null) {
            mostrarError("Debes seleccionar un mecanico");
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Eliminar mecanico");
        confirmacion.setHeaderText(null);
        confirmacion.setContentText(
                "¿Seguro que quieres eliminar este mecanico?");

        if (confirmacion.showAndWait().orElse(ButtonType.CANCEL)
                != ButtonType.OK) {
            return;
        }

        try {

            if (mecanicoDAO.delete(mecanico.getIdMecanico())) {

                cargarMecanicos();
                mostrarMensaje("Mecanico eliminado correctamente");

            } else {
                mostrarError("No se ha podido eliminar el mecanico");
            }

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }


    /**
     * Metodo para mostrar los datos del mecanico seleccionado
     * en los campos del formulario.
     */
    @FXML
    public void seleccionarMecanico() {

        Mecanico mecanico =
                tablaMecanicos.getSelectionModel().getSelectedItem();

        if (mecanico != null) {

            txtNombre.setText(mecanico.getNombre());
            txtApellidos.setText(mecanico.getApellidos());
            txtEspecialidad.setText(mecanico.getEspecialidad());
        }
    }


    /**
     * Metodo para buscar mecanicos por nombre o apellidos.
     */
    @FXML
    public void buscar() {

        try {

            tablaMecanicos.getItems().setAll(
                    mecanicoDAO.findByNombre(txtBuscar.getText().trim()));

            limpiar();

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }


    /**
     * Metodo para buscar mecanicos por especialidad.
     */
    @FXML
    public void buscarPorEspecialidad() {

        try {

            tablaMecanicos.getItems().setAll(
                    mecanicoDAO.findByEspecialidad(
                            txtBuscar.getText().trim()));

            limpiar();

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }


    /**
     * Metodo para buscar mecanicos segun el estado
     * de sus reparaciones.
     */
    @FXML
    public void buscarPorEstado() {

        EstadoReparacion estado = cmbEstado.getValue();

        if (estado == null) {
            mostrarError("Debes seleccionar un estado");
            return;
        }

        try {

            tablaMecanicos.getItems().setAll(
                    mecanicoDAO.findByEstadoReparacion(estado));

            limpiar();

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }


    /**
     * Metodo para buscar mecanicos sin reparaciones.
     */
    @FXML
    public void buscarSinReparaciones() {

        try {

            tablaMecanicos.getItems().setAll(
                    mecanicoDAO.findSinReparaciones());

            limpiar();

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }


    /**
     * Metodo para buscar mecanicos con un numero minimo
     * de reparaciones asignadas.
     */
    @FXML
    public void buscarConMinimoReparaciones() {

        try {

            int minimo = Integer.parseInt(txtBuscar.getText().trim());

            if (minimo < 0) {
                mostrarError("El numero no puede ser negativo");
                return;
            }

            tablaMecanicos.getItems().setAll(
                    mecanicoDAO.findConMinimoReparaciones(minimo));

            limpiar();

        } catch (NumberFormatException e) {

            mostrarError("Introduce un numero entero en el buscador");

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
        txtApellidos.clear();
        txtEspecialidad.clear();

        tablaMecanicos.getSelectionModel().clearSelection();
    }


    /**
     * Metodo para comprobar los campos obligatorios.
     * @return true si los campos son correctos
     */
    private boolean validarCampos() {

        if (txtNombre.getText().isBlank()
                || txtApellidos.getText().isBlank()
                || txtEspecialidad.getText().isBlank()) {

            mostrarError("Debes rellenar todos los campos");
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
