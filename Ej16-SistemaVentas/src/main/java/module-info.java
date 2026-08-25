module ni.edu.uam.ej16sistemaventas {
    requires javafx.controls;
    requires javafx.fxml;


    opens ni.edu.uam.ej16sistemaventas to javafx.fxml;
    exports ni.edu.uam.ej16sistemaventas;
}