module ni.edu.uam.ej15colaimpresion {
    requires javafx.controls;
    requires javafx.fxml;


    opens ni.edu.uam.ej15colaimpresion to javafx.fxml;
    exports ni.edu.uam.ej15colaimpresion;
}