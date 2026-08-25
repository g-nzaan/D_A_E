module ni.edu.uam.ej14colabanco {
    requires javafx.controls;
    requires javafx.fxml;


    opens ni.edu.uam.ej14colabanco to javafx.fxml;
    exports ni.edu.uam.ej14colabanco;
}