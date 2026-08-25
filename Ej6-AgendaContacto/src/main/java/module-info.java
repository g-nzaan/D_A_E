module ni.edu.uam.ej6agendacontacto {
    requires javafx.controls;
    requires javafx.fxml;


    opens ni.edu.uam.ej6agendacontacto to javafx.fxml;
    exports ni.edu.uam.ej6agendacontacto;
}