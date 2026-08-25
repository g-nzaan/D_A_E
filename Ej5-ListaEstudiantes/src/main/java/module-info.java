module ni.edu.uam.ej5listaestudiantes {
    requires javafx.controls;
    requires javafx.fxml;


    opens ni.edu.uam.ej5listaestudiantes to javafx.fxml;
    exports ni.edu.uam.ej5listaestudiantes;
}