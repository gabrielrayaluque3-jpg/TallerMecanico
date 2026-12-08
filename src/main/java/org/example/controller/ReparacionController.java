package org.example.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import org.example.model.DAO.ClienteDAO;
import org.example.model.DAO.MecanicoDAO;
import org.example.model.DAO.ReparacionDAO;
import org.example.model.DAO.VehiculoDAO;

import org.example.model.entity.Cliente;
import org.example.model.entity.Mecanico;
import org.example.model.entity.Reparacion;
import org.example.model.entity.Vehiculo;

import org.example.model.utils.EstadoReparacion;

import java.sql.SQLException;
import java.time.LocalDate;
import org.example.model.DAO.RecambioDAO;
import org.example.model.entity.Recambio;

public class ReparacionController {

    @FXML
    private TableView<Reparacion> tablaReparaciones;

    @FXML
    private TableColumn<Reparacion, Integer> colId;

    @FXML
    private TableColumn<Reparacion, Vehiculo> colVehiculo;

    @FXML
    private TableColumn<Reparacion, Mecanico> colMecanico;

    @FXML
    private TableColumn<Reparacion, LocalDate> colFechaEntrada;

    @FXML
    private TableColumn<Reparacion, LocalDate> colFechaSalida;

    @FXML
    private TableColumn<Reparacion, String> colDescripcion;

    @FXML
    private TableColumn<Reparacion, EstadoReparacion> colEstado;

    @FXML
    private TableColumn<Reparacion, Double> colCosteManoObra;

    @FXML
    private ComboBox<Vehiculo> comboVehiculo;

    @FXML
    private ComboBox<Mecanico> comboMecanico;

    @FXML
    private ComboBox<EstadoReparacion> comboEstado;

    @FXML
    private DatePicker fechaEntrada;

    @FXML
    private DatePicker fechaSalida;

    @FXML
    private TextArea txtDescripcion;

    @FXML
    private TextField txtCosteManoObra;

    @FXML
    private Label lblCosteTotal;

    @FXML
    private ComboBox<Vehiculo> comboBuscarVehiculo;

    @FXML
    private ComboBox<Mecanico> comboBuscarMecanico;

    @FXML
    private ComboBox<Cliente> comboBuscarCliente;

    @FXML
    private ComboBox<EstadoReparacion> comboBuscarEstado;

    @FXML
    private DatePicker fechaInicio;

    @FXML
    private DatePicker fechaFin;

    private ReparacionDAO reparacionDAO = new ReparacionDAO();

    private VehiculoDAO vehiculoDAO = new VehiculoDAO();

    private MecanicoDAO mecanicoDAO = new MecanicoDAO();

    private ClienteDAO clienteDAO = new ClienteDAO();

    private RecambioDAO recambioDAO = new RecambioDAO();


    /**
     * Metodo que se ejecuta al cargar la pantalla.
     */
    @FXML
    public void initialize() {

        colId.setCellValueFactory(
                new PropertyValueFactory<>("idReparacion"));

        colVehiculo.setCellValueFactory(
                new PropertyValueFactory<>("vehiculo"));

        colMecanico.setCellValueFactory(
                new PropertyValueFactory<>("mecanico"));

        colFechaEntrada.setCellValueFactory(
                new PropertyValueFactory<>("fechaEntrada"));

        colFechaSalida.setCellValueFactory(
                new PropertyValueFactory<>("fechaSalida"));

        colDescripcion.setCellValueFactory(
                new PropertyValueFactory<>("descripcion"));

        colEstado.setCellValueFactory(
                new PropertyValueFactory<>("estado"));

        colCosteManoObra.setCellValueFactory(
                new PropertyValueFactory<>("costeManoObra"));

        comboEstado.getItems().setAll(
                EstadoReparacion.values());

        comboBuscarEstado.getItems().setAll(
                EstadoReparacion.values());

        cargarCombos();
        cargarReparaciones();
    }


    /**
     * Metodo para cargar los datos de los ComboBox.
     */
    @FXML
    public void cargarCombos() {

        try {

            comboVehiculo.getItems().setAll(
                    vehiculoDAO.findAll());

            comboBuscarVehiculo.getItems().setAll(
                    comboVehiculo.getItems());

            comboMecanico.getItems().setAll(
                    mecanicoDAO.findAll());

            comboBuscarMecanico.getItems().setAll(
                    comboMecanico.getItems());

            comboBuscarCliente.getItems().setAll(
                    clienteDAO.findAll());

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }


    /**
     * Metodo para cargar todas las reparaciones.
     */
    @FXML
    public void cargarReparaciones() {

        try {

            tablaReparaciones.getItems().setAll(
                    reparacionDAO.findAll());

            limpiar();

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }


    /**
     * Metodo para guardar una nueva reparacion.
     */
    @FXML
    public void guardar() {

        if (!validarCampos()) {
            return;
        }

        Reparacion reparacion = new Reparacion(
                0,
                comboVehiculo.getValue(),
                comboMecanico.getValue(),
                fechaEntrada.getValue(),
                fechaSalida.getValue(),
                txtDescripcion.getText().trim(),
                comboEstado.getValue(),
                Double.parseDouble(
                        txtCosteManoObra.getText().trim())
        );

        try {

            if (reparacionDAO.save(reparacion)) {

                cargarReparaciones();
                mostrarMensaje(
                        "Reparacion guardada correctamente");

            } else {
                mostrarError(
                        "No se ha podido guardar la reparacion");
            }

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }


    /**
     * Metodo para modificar la reparacion seleccionada.
     */
    @FXML
    public void modificar() {

        Reparacion seleccionada =
                tablaReparaciones.getSelectionModel()
                        .getSelectedItem();

        if (seleccionada == null) {
            mostrarError("Debes seleccionar una reparacion");
            return;
        }

        if (!validarCampos()) {
            return;
        }

        Reparacion reparacion = new Reparacion(
                seleccionada.getIdReparacion(),
                comboVehiculo.getValue(),
                comboMecanico.getValue(),
                fechaEntrada.getValue(),
                fechaSalida.getValue(),
                txtDescripcion.getText().trim(),
                comboEstado.getValue(),
                Double.parseDouble(
                        txtCosteManoObra.getText().trim())
        );

        try {

            if (reparacionDAO.update(reparacion)) {

                cargarReparaciones();
                mostrarMensaje(
                        "Reparacion modificada correctamente");

            } else {
                mostrarError(
                        "No se ha podido modificar la reparacion");
            }

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }


    /**
     * Metodo para eliminar la reparacion seleccionada.
     */
    @FXML
    public void eliminar() {

        Reparacion reparacion =
                tablaReparaciones.getSelectionModel()
                        .getSelectedItem();

        if (reparacion == null) {
            mostrarError("Debes seleccionar una reparacion");
            return;
        }

        Alert confirmacion =
                new Alert(Alert.AlertType.CONFIRMATION);

        confirmacion.setTitle("Eliminar reparacion");
        confirmacion.setHeaderText(null);
        confirmacion.setContentText(
                "¿Seguro que quieres eliminar esta reparacion?");

        if (confirmacion.showAndWait()
                .orElse(ButtonType.CANCEL) != ButtonType.OK) {
            return;
        }

        try {

            if (reparacionDAO.delete(reparacion)) {

                cargarReparaciones();
                mostrarMensaje(
                        "Reparacion eliminada correctamente");

            } else {
                mostrarError(
                        "No se ha podido eliminar la reparacion");
            }

        } catch (SQLException e) {

            if (e.getErrorCode() == 1451) {
                mostrarError(
                        "No puedes eliminar una reparacion "
                                + "con recambios asociados");
            } else {
                mostrarError(e.getMessage());
            }
        }
    }


    /**
     * Metodo para mostrar los datos de la reparacion
     * seleccionada en el formulario.
     */
    @FXML
    public void seleccionarReparacion() {

        Reparacion reparacion =
                tablaReparaciones.getSelectionModel()
                        .getSelectedItem();

        if (reparacion != null) {

            comboVehiculo.setValue(null);
            comboMecanico.setValue(null);

            for (Vehiculo vehiculo : comboVehiculo.getItems()) {

                if (vehiculo.getIdVehiculo() ==
                        reparacion.getVehiculo().getIdVehiculo()) {

                    comboVehiculo.setValue(vehiculo);
                    break;
                }
            }

            for (Mecanico mecanico : comboMecanico.getItems()) {

                if (mecanico.getIdMecanico() ==
                        reparacion.getMecanico().getIdMecanico()) {

                    comboMecanico.setValue(mecanico);
                    break;
                }
            }

            comboEstado.setValue(reparacion.getEstado());

            fechaEntrada.setValue(
                    reparacion.getFechaEntrada());

            fechaSalida.setValue(
                    reparacion.getFechaSalida());

            txtDescripcion.setText(
                    reparacion.getDescripcion());

            txtCosteManoObra.setText(
                    String.valueOf(
                            reparacion.getCosteManoObra()));

            lblCosteTotal.setText("No disponible");

            try {

                double total =
                        reparacionDAO.getCosteTotal(reparacion);

                lblCosteTotal.setText(
                        String.format("%.2f euros", total));

            } catch (SQLException e) {
                mostrarError(e.getMessage());
            }
        }
    }


    /**
     * Metodo para buscar reparaciones por su estado.
     */
    @FXML
    public void buscarPorEstado() {

        EstadoReparacion estado =
                comboBuscarEstado.getValue();

        if (estado == null) {
            mostrarError("Debes seleccionar un estado");
            return;
        }

        try {

            tablaReparaciones.getItems().setAll(
                    reparacionDAO.findByEstado(estado));

            limpiar();

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }


    /**
     * Metodo para consultar el historial de un vehiculo.
     */
    @FXML
    public void buscarPorVehiculo() {

        Vehiculo vehiculo =
                comboBuscarVehiculo.getValue();

        if (vehiculo == null) {
            mostrarError("Debes seleccionar un vehiculo");
            return;
        }

        try {

            tablaReparaciones.getItems().setAll(
                    reparacionDAO.findByVehiculo(vehiculo));

            limpiar();

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }


    /**
     * Metodo para consultar las reparaciones
     * asignadas a un mecanico.
     */
    @FXML
    public void buscarPorMecanico() {

        Mecanico mecanico =
                comboBuscarMecanico.getValue();

        if (mecanico == null) {
            mostrarError("Debes seleccionar un mecanico");
            return;
        }

        try {

            tablaReparaciones.getItems().setAll(
                    reparacionDAO.findByMecanico(mecanico));

            limpiar();

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }


    /**
     * Metodo para consultar las reparaciones de un cliente.
     */
    @FXML
    public void buscarPorCliente() {

        Cliente cliente =
                comboBuscarCliente.getValue();

        if (cliente == null) {
            mostrarError("Debes seleccionar un cliente");
            return;
        }

        try {

            tablaReparaciones.getItems().setAll(
                    reparacionDAO.findByCliente(cliente));

            limpiar();

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }


    /**
     * Metodo para buscar reparaciones entre dos fechas.
     */
    @FXML
    public void buscarPorFechas() {

        LocalDate inicio = fechaInicio.getValue();
        LocalDate fin = fechaFin.getValue();

        if (inicio == null || fin == null) {

            mostrarError("Debes seleccionar las dos fechas");
            return;
        }

        if (fin.isBefore(inicio)) {

            mostrarError(
                    "La fecha final no puede ser anterior a la inicial");
            return;
        }

        try {

            tablaReparaciones.getItems().setAll(
                    reparacionDAO.findByFechas(inicio, fin));

            limpiar();

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }


    /**
     * Metodo para limpiar el formulario.
     */
    @FXML
    public void limpiar() {

        comboVehiculo.setValue(null);
        comboMecanico.setValue(null);

        comboEstado.setValue(
                EstadoReparacion.PENDIENTE);

        fechaEntrada.setValue(LocalDate.now());
        fechaSalida.setValue(null);

        txtDescripcion.clear();
        txtCosteManoObra.setText("0.0");

        lblCosteTotal.setText("-");

        tablaReparaciones.getSelectionModel()
                .clearSelection();
    }


    /**
     * Metodo para comprobar los datos introducidos.
     * @return true si los campos son correctos
     */
    private boolean validarCampos() {

        if (comboVehiculo.getValue() == null
                || comboMecanico.getValue() == null
                || comboEstado.getValue() == null
                || fechaEntrada.getValue() == null
                || txtDescripcion.getText().isBlank()
                || txtCosteManoObra.getText().isBlank()) {

            mostrarError("Debes rellenar los campos obligatorios");
            return false;
        }

        if (fechaSalida.getValue() != null
                && fechaSalida.getValue()
                .isBefore(fechaEntrada.getValue())) {

            mostrarError(
                    "La fecha de salida no puede ser anterior "
                            + "a la fecha de entrada");

            return false;
        }

        if (comboEstado.getValue() ==
                EstadoReparacion.FINALIZADA
                && fechaSalida.getValue() == null) {

            mostrarError(
                    "Una reparacion finalizada debe tener fecha de salida");

            return false;
        }

        if (comboEstado.getValue() !=
                EstadoReparacion.FINALIZADA
                && fechaSalida.getValue() != null) {

            mostrarError(
                    "Solo las reparaciones finalizadas "
                            + "pueden tener fecha de salida");

            return false;
        }

        try {

            double coste = Double.parseDouble(
                    txtCosteManoObra.getText().trim());

            if (!Double.isFinite(coste) || coste < 0) {

                mostrarError(
                        "El coste de mano de obra debe ser valido "
                                + "y no negativo");

                return false;
            }

        } catch (NumberFormatException e) {

            mostrarError(
                    "El coste de mano de obra debe ser numerico");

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

    /**
     * Metodo para consultar los recambios asociados
     * a la reparacion seleccionada.
     */
    @FXML
    public void verRecambios() {

        Reparacion reparacion =
                tablaReparaciones.getSelectionModel()
                        .getSelectedItem();

        if (reparacion == null) {
            mostrarError("Debes seleccionar una reparacion");
            return;
        }

        try {

            TableView<Recambio> tabla = new TableView<>();

            TableColumn<Recambio, String> nombre =
                    new TableColumn<>("Nombre");

            nombre.setCellValueFactory(
                    new PropertyValueFactory<>("nombre"));

            nombre.setPrefWidth(250);

            TableColumn<Recambio, String> referencia =
                    new TableColumn<>("Referencia");

            referencia.setCellValueFactory(
                    new PropertyValueFactory<>("referencia"));

            referencia.setPrefWidth(150);

            TableColumn<Recambio, Double> precio =
                    new TableColumn<>("Precio (€)");

            precio.setCellValueFactory(
                    new PropertyValueFactory<>("precio"));

            precio.setPrefWidth(100);

            tabla.getColumns().add(nombre);
            tabla.getColumns().add(referencia);
            tabla.getColumns().add(precio);

            tabla.getItems().setAll(
                    recambioDAO.findByReparacion(reparacion));

            Dialog<ButtonType> ventana = new Dialog<>();

            ventana.setTitle("Recambios utilizados");

            ventana.setHeaderText(
                    "Recambios de la reparacion "
                            + reparacion.getIdReparacion());

            ventana.getDialogPane().setContent(tabla);

            ventana.getDialogPane().getButtonTypes()
                    .add(ButtonType.CLOSE);

            ventana.showAndWait();

        } catch (SQLException e) {
            mostrarError(e.getMessage());
        }
    }
}