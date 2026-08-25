package ni.edu.uam.ej12invertirtexto;

import java.util.Stack;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {
    @FXML private TextField txtTexto;
    @FXML private Label lblResultado;
    @FXML
    public void invertir() {
        String texto = txtTexto.getText();
        if (texto.isEmpty()) {
            lblResultado.setText("Ingrese un texto");
            return;
        }
        Stack<Character> pila = new Stack<>();
        for (int i = 0; i < texto.length(); i++) pila.push(texto.charAt(i));
        String invertido = "";
        while (!pila.empty()) invertido += pila.pop();
        lblResultado.setText(invertido);
    }
}
