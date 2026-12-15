module edu.marcos.tutorialcl.examen_mcv {
    requires javafx.controls;
    requires javafx.fxml;


    opens edu.marcos.tutorialcl.examen_mcv to javafx.fxml;
    exports edu.marcos.tutorialcl.examen_mcv;
    exports edu.marcos.tutorialcl.examen_mcv.controladores;
    opens edu.marcos.tutorialcl.examen_mcv.controladores to javafx.fxml;
}