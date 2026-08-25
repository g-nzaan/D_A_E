module ni.edu.uam.ej3ordenamientonumeros {
    requires javafx.controls;
    requires javafx.fxml;


    opens ni.edu.uam.ej3ordenamientonumeros to javafx.fxml;
    exports ni.edu.uam.ej3ordenamientonumeros;
}