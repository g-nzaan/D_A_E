module ni.edu.uam.ej9pilanumeros {
    requires javafx.controls;
    requires javafx.fxml;


    opens ni.edu.uam.ej9pilanumeros to javafx.fxml;
    exports ni.edu.uam.ej9pilanumeros;
}