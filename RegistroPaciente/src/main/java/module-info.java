module ni.edu.uam.registropaciente {
    requires javafx.controls;
    requires javafx.fxml;
    requires static lombok;
    requires java.desktop;


    opens ni.edu.uam.registropaciente to javafx.fxml;
    exports ni.edu.uam.registropaciente;
    exports ni.edu.uam.registropaciente.models;
    opens ni.edu.uam.registropaciente.models to javafx.fxml;
}