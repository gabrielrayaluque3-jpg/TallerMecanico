package org.example.model.controller;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import java.net.URL;

    public class MainController {

        @FXML
        private StackPane panelCentral;

        @FXML
        public void mostrarInicio() {

            Label label = new Label("Bienvenido al taller mecanico");
            label.setStyle("-fx-font-size: 25px;");

            panelCentral.getChildren().clear();
            panelCentral.getChildren().add(label);
        }

        @FXML
        public void mostrarClientes() {
            cargarVista("cliente.fxml");
        }

        @FXML
        public void mostrarVehiculos() {
            cargarVista("vehiculo.fxml");
        }

        @FXML
        public void mostrarMecanicos() {
            cargarVista("mecanico.fxml");
        }

        @FXML
        public void mostrarReparaciones() {
            cargarVista("reparacion.fxml");
        }

        @FXML
        public void mostrarRecambios() {
            cargarVista("recambio.fxml");
        }

        @FXML
        public void mostrarDetalles() {
            cargarVista("detalleReparacion.fxml");
        }

        /**
         * Metodo para cargar una vista en el panel central.
         * @param archivo nombre del archivo FXML
         */
        private void cargarVista(String archivo) {

            try {

                URL ruta = getClass().getResource("/fxml/" + archivo);

                if (ruta == null) {
                    panelCentral.getChildren().clear();
                    panelCentral.getChildren().add(
                            new Label("Pantalla pendiente de crear"));
                    return;
                }

                FXMLLoader loader = new FXMLLoader(ruta);
                Parent vista = loader.load();

                panelCentral.getChildren().clear();
                panelCentral.getChildren().add(vista);

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }


