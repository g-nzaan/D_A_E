package ni.edu.uam.ej10sistemadeshacer;

import java.util.Stack;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {
    Stack<String> operaciones = new Stack<>();
    @FXML private TextField txtOperacion;
    @FXML private Label lblResultado;
    @FXML
    public void guardar() {
        String operacion = txtOperacion.getText().trim();
        if (operacion.isEmpty()) {
            lblResultado.setText("Ingrese una operación");
            return;
        }
        operaciones.push(operacion);
        txtOperacion.clear();
        lblResultado.setText("Operación guardada");
    }
    @FXML
    public void deshacer() {
        if (operaciones.empty()) lblResultado.setText("No hay operaciones");
        else lblResultado.setText("Se deshizo: " + operaciones.pop());
    }
    @FXML
    public void mostrarActual() {
        if (operaciones.empty()) lblResultado.setText("No hay operación actual");
        else lblResultado.setText("Actual: " + operaciones.peek());
    }
}
