package ni.edu.uam.ej20sistemagestion;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {
    int[] numeros = new int[5];
    int posicion = 0;
    ArrayList<String> lista = new ArrayList<>();
    Stack<String> pila = new Stack<>();
    Queue<String> cola = new LinkedList<>();
    @FXML private TextField txtDato;
    @FXML private Label lblResultado;
    @FXML
    public void agregarNumero() {
        try {
            if (posicion >= 5) {
                lblResultado.setText("Arreglo lleno");
                return;
            }
            numeros[posicion] = Integer.parseInt(txtDato.getText());
            posicion++;
            txtDato.clear();
            lblResultado.setText("Número agregado al arreglo");
        } catch (Exception e) {
            lblResultado.setText("Ingrese un número válido");
        }
    }
    @FXML
    public void agregarLista() {
        String dato = txtDato.getText().trim();
        if (dato.isEmpty()) {
            lblResultado.setText("Ingrese un dato");
            return;
        }
        lista.add(dato);
        txtDato.clear();
        lblResultado.setText("Dato agregado a la lista");
    }
    @FXML
    public void agregarPila() {
        String dato = txtDato.getText().trim();
        if (dato.isEmpty()) {
            lblResultado.setText("Ingrese un dato");
            return;
        }
        pila.push(dato);
        txtDato.clear();
        lblResultado.setText("Dato agregado a la pila");
    }
    @FXML
    public void quitarPila() {
        if (pila.empty()) lblResultado.setText("La pila está vacía");
        else lblResultado.setText("Se quitó: " + pila.pop());
    }
    @FXML
    public void agregarCola() {
        String dato = txtDato.getText().trim();
        if (dato.isEmpty()) {
            lblResultado.setText("Ingrese un dato");
            return;
        }
        cola.add(dato);
        txtDato.clear();
        lblResultado.setText("Dato agregado a la cola");
    }
    @FXML
    public void atender() {
        if (cola.isEmpty()) lblResultado.setText("La cola está vacía");
        else lblResultado.setText("Atendido: " + cola.poll());
    }
    @FXML
    public void mostrar() {
        String texto = "Arreglo: ";
        for (int i = 0; i < posicion; i++) texto += numeros[i] + " ";
        texto += "\nLista: " + lista;
        texto += "\nPila: " + pila;
        texto += "\nCola: " + cola;
        lblResultado.setText(texto);
    }
}