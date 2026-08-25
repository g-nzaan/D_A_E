module ni.edu.uam.ej20sistemagestion {
    requires javafx.controls;
    requires javafx.fxml;


    opens ni.edu.uam.ej20sistemagestion to javafx.fxml;
    exports ni.edu.uam.ej20sistemagestion;
}