package Navegar;

public enum ViewType {
    LOGIN("login-view.fxml" , "Inicio de sesión"),
    BIENVENIDA("bienvenida-view.fxml" , "Bienvenida" );

    private static final String Carpeta_VISTAS= "/edu/marcos/tutorialcl/examen_mcv/views/";

    private final String ArchivoFXML;
    private final String Titulo;

    ViewType(String archivoFXML, String titulo) {
        ArchivoFXML = archivoFXML;
        Titulo = titulo;
    }

    public String getArchivoFXML() {
        return Carpeta_VISTAS + ArchivoFXML;
    }

    public String getTitulo() {
        return Carpeta_VISTAS + Titulo;
    }
}
