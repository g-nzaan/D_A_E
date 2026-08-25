module ni.edu.uam.ej18sistematurnos {
    requires javafx.controls;
    requires javafx.fxml;


    opens ni.edu.uam.ej18sistematurnos to javafx.fxml;
    exports ni.edu.uam.ej18sistematurnos;
}