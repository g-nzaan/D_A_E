package ni.edu.uam.distribuidoraejercicio;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class InventarioApplication extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(
                getClass().getResource("/ni/edu/uam/distribuidoraejercicio/inventario-view.fxml")
        );
        Scene scene = new Scene(fxmlLoader.load(), 750, 500);
        stage.setTitle("Inventario - Distribuidora El Güegüense");
        stage.setScene(scene);
        stage.show();
    }
}