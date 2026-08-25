package ni.edu.uam.ej18sistematurnos;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {
    Queue<String> clientes = new LinkedList<>();
    ArrayList<String> historial = new ArrayList<>();
    int turno = 1;
    @FXML private TextField txtCliente;
    @FXML private Label lblResultado;
    @FXML
    public void registrar() {
        String cliente = txtCliente.getText().trim();
        if (cliente.isEmpty()) {
            lblResultado.setText("Ingrese un cliente");
            return;
        }
        String dato = "Turno " + turno + ": " + cliente;
        clientes.add(dato);
        turno++;
        txtCliente.clear();
        lblResultado.setText("Asignado: " + dato);
    }
    @FXML
    public void atender() {
        if (clientes.isEmpty()) {
            lblResultado.setText("No hay clientes");
            return;
        }
        String cliente = clientes.poll();
        historial.add(cliente);
        lblResultado.setText("Atendido: " + cliente);
    }
    @FXML
    public void pendientes() {
        lblResultado.setText("Pendientes: " + clientes.size());
    }
    @FXML
    public void mostrarHistorial() {
        if (historial.isEmpty()) {
            lblResultado.setText("No hay historial");
            return;
        }
        String texto = "";
        for (String cliente : historial) texto += cliente + "\n";
        lblResultado.setText(texto);
    }
}