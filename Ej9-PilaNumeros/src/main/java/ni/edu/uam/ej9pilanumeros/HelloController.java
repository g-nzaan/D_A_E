package ni.edu.uam.ej9pilanumeros;

import java.util.Stack;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {
    Stack<Integer> pila = new Stack<>();
    @FXML private TextField txtNumero;
    @FXML private Label lblResultado;
    @FXML
    public void push() {
        try {
            pila.push(Integer.parseInt(txtNumero.getText()));
            txtNumero.clear();
            lblResultado.setText("Número agregado");
        } catch (Exception e) {
            lblResultado.setText("Ingrese un número válido");
        }
    }
    @FXML
    public void pop() {
        if (pila.empty()) lblResultado.setText("La pila está vacía");
        else lblResultado.setText("Se eliminó: " + pila.pop());
    }
    @FXML
    public void peek() {
        if (pila.empty()) lblResultado.setText("La pila está vacía");
        else lblResultado.setText("Último: " + pila.peek());
    }
    @FXML
    public void mostrar() {
        lblResultado.setText("Pila: " + pila);
    }
    @FXML
    public void vacia() {
        if (pila.empty()) lblResultado.setText("Sí, está vacía");
        else lblResultado.setText("No, no está vacía");
    }
}
