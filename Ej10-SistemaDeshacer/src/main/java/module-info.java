module ni.edu.uam.ej10sistemadeshacer {
    requires javafx.controls;
    requires javafx.fxml;


    opens ni.edu.uam.ej10sistemadeshacer to javafx.fxml;
    exports ni.edu.uam.ej10sistemadeshacer;
}