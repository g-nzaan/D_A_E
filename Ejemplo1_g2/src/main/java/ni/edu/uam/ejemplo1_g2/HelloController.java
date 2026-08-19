package ni.edu.uam.ejemplo1_g2;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class HelloController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("¡Bienvenido a la aplicación!");
    }

    @FXML
    protected  void ohHelloButtonClick() {welcomeText.setText("Oh, hello!");}
}
