package ni.edu.uam.ej17sistemabiblioteca;

import java.util.ArrayList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {
    ArrayList<String> libros = new ArrayList<>();
    ArrayList<Boolean> disponibles = new ArrayList<>();
    @FXML private TextField txtLibro;
    @FXML private Label lblResultado;
    @FXML
    public void registrar() {
        String libro = txtLibro.getText().trim();
        if (libro.isEmpty()) {
            lblResultado.setText("Ingrese un libro");
            return;
        }
        libros.add(libro);
        disponibles.add(true);
        txtLibro.clear();
        lblResultado.setText("Libro registrado");
    }
    @FXML
    public void buscar() {
        int posicion = libros.indexOf(txtLibro.getText().trim());
        if (posicion == -1) lblResultado.setText("Libro no encontrado");
        else if (disponibles.get(posicion)) lblResultado.setText("Libro disponible");
        else lblResultado.setText("Libro prestado");
    }
    @FXML
    public void prestar() {
        int posicion = libros.indexOf(txtLibro.getText().trim());
        if (posicion == -1) lblResultado.setText("Libro no encontrado");
        else if (!disponibles.get(posicion)) lblResultado.setText("El libro ya está prestado");
        else {
            disponibles.set(posicion, false);
            lblResultado.setText("Libro prestado");
        }
    }
    @FXML
    public void devolver() {
        int posicion = libros.indexOf(txtLibro.getText().trim());
        if (posicion == -1) lblResultado.setText("Libro no encontrado");
        else {
            disponibles.set(posicion, true);
            lblResultado.setText("Libro devuelto");
        }
    }
    @FXML
    public void contar() {
        int cantidad = 0;
        for (int i = 0; i < disponibles.size(); i++) {
            if (disponibles.get(i)) cantidad++;
        }
        lblResultado.setText("Disponibles: " + cantidad);
    }
}