package ni.edu.uam.ej11verificadorparentesis;

import java.util.Stack;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {
    @FXML private TextField txtExpresion;
    @FXML private Label lblResultado;
    @FXML
    public void verificar() {
        String expresion = txtExpresion.getText().trim();
        if (expresion.isEmpty()) {
            lblResultado.setText("Ingrese una expresión");
            return;
        }
        Stack<Character> pila = new Stack<>();
        boolean correcto = true;
        for (int i = 0; i < expresion.length(); i++) {
            char letra = expresion.charAt(i);
            if (letra == '(') pila.push(letra);
            if (letra == ')') {
                if (pila.empty()) {
                    correcto = false;
                    break;
                }
                pila.pop();
            }
        }
        if (correcto && pila.empty()) lblResultado.setText("Paréntesis correctos");
        else lblResultado.setText("Paréntesis incorrectos");
    }
}
