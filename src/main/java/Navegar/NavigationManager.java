package Navegar;

import edu.marcos.tutorialcl.examen_mcv.controladores.layoutPrincipal;
import edu.marcos.tutorialcl.examen_mcv.controladores.bienvenida;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.BorderPane;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.URL;

public class NavigationManager {

    private final BorderPane layoutPrincipal;
    private layoutPrincipal controladorPrincipal;
    private String nombreUsuario;

    public NavigationManager(BorderPane layoutPrincipal) {
        this.layoutPrincipal = layoutPrincipal;
    }

    public void setControladorPrincipal(layoutPrincipal controladorPrincipal) {
        this.controladorPrincipal = controladorPrincipal;
    }

    public void navegarA(ViewType destino) {

        URL ubicacion = NavigationManager.class
                .getResource(destino.getRutaFXML());

        if (ubicacion == null) {
            throw new IllegalStateException(
                    "No existe el FXML: " + destino.getRutaFXML());
        }

        FXMLLoader loader = new FXMLLoader(ubicacion);

        final Parent nuevaVista;

        try {
            nuevaVista = loader.load();
        } catch (IOException ex) {
            throw new UncheckedIOException(ex);
        }

        Object controlador = loader.getController();

        if (controlador instanceof NavigationAware navegable) {
            navegable.setNavigationManager(this);
        }

        if (controlador instanceof bienvenida vistaBienvenida) {
            vistaBienvenida.setNombreUsuario(nombreUsuario);
        }

        layoutPrincipal.setCenter(nuevaVista);
    }

    public void iniciarSesion(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
        navegarA(ViewType.BIENVENIDA);
        controladorPrincipal.setSesionIniciada(true);
    }

    public void cerrarSesion() {
        nombreUsuario = null;
        navegarA(ViewType.LOGIN);
        controladorPrincipal.setSesionIniciada(false);
    }
}