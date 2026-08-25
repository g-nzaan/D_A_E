package ni.edu.uam.ej19editordeshacerrehacer;

import java.util.Stack;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {
    Stack<String> deshacer = new Stack<>();
    Stack<String> rehacer = new Stack<>();
    String actual = "";
    @FXML private TextField txtTexto;
    @FXML private Label lblResultado;
    @FXML
    public void guardar() {
        String nuevo = txtTexto.getText();
        if (nuevo.isEmpty()) {
            lblResultado.setText("Ingrese un texto");
            return;
        }
        deshacer.push(actual);
        actual = nuevo;
        rehacer.clear();
        lblResultado.setText("Cambio guardado");
    }
    @FXML
    public void deshacer() {
        if (deshacer.empty()) {
            lblResultado.setText("No hay cambios para deshacer");
            return;
        }
        rehacer.push(actual);
        actual = deshacer.pop();
        lblResultado.setText("Actual: " + actual);
    }
    @FXML
    public void rehacer() {
        if (rehacer.empty()) {
            lblResultado.setText("No hay cambios para rehacer");
            return;
        }
        deshacer.push(actual);
        actual = rehacer.pop();
        lblResultado.setText("Actual: " + actual);
    }
    @FXML
    public void mostrar() {
        lblResultado.setText("Actual: " + actual);
    }
}