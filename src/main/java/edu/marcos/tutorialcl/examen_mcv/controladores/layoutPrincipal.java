package edu.marcos.tutorialcl.examen_mcv.controladores;

import Navegar.NavigationManager;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;

public class layoutPrincipal {

    @FXML
    private BorderPane layoutPrincipal;

    @FXML
    private Button btnCerrarSesion;

    private NavigationManager navigationManager;

    public void setNavigationManager(NavigationManager navigationManager) {
        this.navigationManager = navigationManager;
    }

    public void setSesionIniciada(boolean iniciada) {
        btnCerrarSesion.setDisable(!iniciada);
    }

    @FXML
    void cerrarSesion() {
        navigationManager.cerrarSesion();
    }
}
