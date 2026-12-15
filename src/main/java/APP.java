package edu.marcos.tutorialcl.examen_mcv;

import Navegar.NavigationManager;
import Navegar.ViewType;
import edu.marcos.tutorialcl.examen_mcv.controladores.layoutPrincipal;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;

public class APP extends Application {

    @Override
    public void start(Stage stage)
            throws IOException {

        FXMLLoader loader = new FXMLLoader(
                APP.class.getResource("/edu/marcos/tutorialcl/examen_mcv/views/layoutPrincipal.fxml")
        );

        BorderPane layout = loader.load();

        layoutPrincipal controlador = loader.getController();

        NavigationManager manager = new NavigationManager(layout);
        controlador.setNavigationManager(manager);
        manager.setControladorPrincipal(controlador);

        manager.navegarA(ViewType.LOGIN);

        Scene scene = new Scene(layout);

        stage.setTitle("Portal de acceso");
        stage.setScene(scene);
        stage.show();
    }
}