module ni.edu.uam.distribuidoraejercicio {
    requires javafx.controls;
    requires javafx.fxml;
    requires static lombok;

    opens ni.edu.uam.distribuidoraejercicio to javafx.fxml;
    opens ni.edu.uam.distribuidoraejercicio.controllers to javafx.fxml;
    opens ni.edu.uam.distribuidoraejercicio.models to javafx.base;

    exports ni.edu.uam.distribuidoraejercicio;
    exports ni.edu.uam.distribuidoraejercicio.controllers;
    exports ni.edu.uam.distribuidoraejercicio.models;
}