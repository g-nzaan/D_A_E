module ni.edu.uam.ej7inventario {
    requires javafx.controls;
    requires javafx.fxml;


    opens ni.edu.uam.ej7inventario to javafx.fxml;
    exports ni.edu.uam.ej7inventario;
}