package edu.marcos.tutorialcl.examen_mcv.controladores;

import Navegar.NavigationAware;
import Navegar.NavigationManager;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class login implements NavigationAware {

    @FXML
    private TextField txtUsuario;

    @FXML
    private PasswordField txtContrasena;

    @FXML
    private Label lblMensaje;

    private NavigationManager navigationManager;

    @Override
    public void setNavigationManager(NavigationManager navigationManager) {
        this.navigationManager = navigationManager;
    }

    @FXML
    void comprobarAcceso() {

        String usuario = txtUsuario.getText();
        String contrasena = txtContrasena.getText();

        if (usuario.equals("MarcosCernadas") && contrasena.equals("12345HOLA")) {
            navigationManager.iniciarSesion(usuario);
        } else {
            lblMensaje.setText("Credenciales incorrectas");
        }
    }
}