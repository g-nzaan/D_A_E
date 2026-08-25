module ni.edu.uam.ej2busquedaarreglo {
    requires javafx.controls;
    requires javafx.fxml;


    opens ni.edu.uam.ej2busquedaarreglo to javafx.fxml;
    exports ni.edu.uam.ej2busquedaarreglo;
}