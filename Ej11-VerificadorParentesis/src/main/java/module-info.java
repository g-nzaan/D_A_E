module ni.edu.uam.ej11verificadorparentesis {
    requires javafx.controls;
    requires javafx.fxml;


    opens ni.edu.uam.ej11verificadorparentesis to javafx.fxml;
    exports ni.edu.uam.ej11verificadorparentesis;
}