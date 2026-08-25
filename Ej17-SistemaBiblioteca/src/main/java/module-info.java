module ni.edu.uam.ej17sistemabiblioteca {
    requires javafx.controls;
    requires javafx.fxml;


    opens ni.edu.uam.ej17sistemabiblioteca to javafx.fxml;
    exports ni.edu.uam.ej17sistemabiblioteca;
}