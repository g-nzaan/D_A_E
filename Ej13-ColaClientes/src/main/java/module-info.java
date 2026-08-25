module ni.edu.uam.ej13colaclientes {
    requires javafx.controls;
    requires javafx.fxml;


    opens ni.edu.uam.ej13colaclientes to javafx.fxml;
    exports ni.edu.uam.ej13colaclientes;
}