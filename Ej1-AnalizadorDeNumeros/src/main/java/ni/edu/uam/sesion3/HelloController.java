package ni.edu.uam.sesion3;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import ni.edu.uam.sesion3.utils.MisDatos;

public class HelloController {

    MisDatos datos = new MisDatos();
    @FXML
    private TextField txtNumber;

    @FXML
    protected void onCalcClick() {

    }

    private void Add(){
        int number = Integer.parseInt(txtNumber.getText());
        datos.add(number);
    }
}
