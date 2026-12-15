package edu.marcos.tutorialcl.examen_mcv.controladores;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class bienvenida {

    @FXML
    private Label lblBienvenida;

    public void setNombreUsuario(String nombreUsuario) {
        lblBienvenida.setText("Bienvenido, " + nombreUsuario);
    }
}