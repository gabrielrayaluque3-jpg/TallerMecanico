package org.example.model;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.model.connection.MySQLConnection;

public class Principal extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        FXMLLoader fxmlLoader = new FXMLLoader(
                getClass().getResource("/fxml/main.fxml"));

        Scene scene = new Scene(fxmlLoader.load(), 1000, 650);

        stage.setTitle("Taller Mecanico");
        stage.setScene(scene);
        stage.show();
    }

    @Override
    public void stop() {
        MySQLConnection.close();
    }

    public static void main(String[] args) {
        launch(args);
    }
}