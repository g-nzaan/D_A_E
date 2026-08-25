package ni.edu.uam.ej5listaestudiantes;

import java.util.ArrayList;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class HelloApplication extends Application {
    ArrayList<String> estudiantes = new ArrayList<>();
    TextField txtNombre = new TextField();
    Label lblResultado = new Label("Ingrese un estudiante");
    @Override
    public void start(Stage stage) {
        Label lblTitulo = new Label("Lista de estudiantes");
        txtNombre.setMaxWidth(200);
        Button btnAgregar = new Button("Agregar");
        Button btnBuscar = new Button("Buscar");
        Button btnEliminar = new Button("Eliminar");
        Button btnCantidad = new Button("Cantidad");
        btnAgregar.setOnAction(e -> agregar());
        btnBuscar.setOnAction(e -> buscar());
        btnEliminar.setOnAction(e -> eliminar());
        btnCantidad.setOnAction(e -> cantidad());
        lblResultado.setWrapText(true);
        lblResultado.setAlignment(Pos.CENTER);
        VBox root = new VBox(10, lblTitulo, txtNombre, btnAgregar, btnBuscar, btnEliminar, btnCantidad, lblResultado);
        root.setAlignment(Pos.CENTER);
        Scene scene = new Scene(root, 400, 400);
        stage.setTitle("Ejercicio 5");
        stage.setScene(scene);
        stage.show();
    }
    public void agregar() {
        String nombre = txtNombre.getText().trim();
        if (nombre.isEmpty()) {
            lblResultado.setText("Ingrese un nombre");
            return;
        }
        estudiantes.add(nombre);
        txtNombre.clear();
        lblResultado.setText("Estudiante agregado");
    }
    public void buscar() {
        if (estudiantes.contains(txtNombre.getText().trim())) lblResultado.setText("Estudiante encontrado");
        else lblResultado.setText("Estudiante no encontrado");
    }
    public void eliminar() {
        if (estudiantes.remove(txtNombre.getText().trim())) lblResultado.setText("Estudiante eliminado");
        else lblResultado.setText("Estudiante no encontrado");
    }
    public void cantidad() {
        lblResultado.setText("Cantidad: " + estudiantes.size());
    }
    public static void main(String[] args) {
        launch();
    }
}
