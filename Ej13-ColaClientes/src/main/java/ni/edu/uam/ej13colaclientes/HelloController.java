package ni.edu.uam.ej13colaclientes;

import java.util.LinkedList;
import java.util.Queue;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {
    Queue<String> clientes = new LinkedList<>();
    @FXML private TextField txtCliente;
    @FXML private Label lblResultado;
    @FXML
    public void agregar() {
        String cliente = txtCliente.getText().trim();
        if (cliente.isEmpty()) {
            lblResultado.setText("Ingrese un cliente");
            return;
        }
        clientes.add(cliente);
        txtCliente.clear();
        lblResultado.setText("Cliente agregado");
    }
    @FXML
    public void atender() {
        if (clientes.isEmpty()) lblResultado.setText("No hay clientes");
        else lblResultado.setText("Atendido: " + clientes.poll());
    }
    @FXML
    public void siguiente() {
        if (clientes.isEmpty()) lblResultado.setText("No hay clientes");
        else lblResultado.setText("Siguiente: " + clientes.peek());
    }
    @FXML
    public void cantidad() {
        lblResultado.setText("Cantidad: " + clientes.size());
    }
}
