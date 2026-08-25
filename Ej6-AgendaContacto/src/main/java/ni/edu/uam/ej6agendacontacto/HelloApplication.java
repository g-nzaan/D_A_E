package ni.edu.uam.ej6agendacontacto;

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
    ArrayList<String> nombres = new ArrayList<>();
    ArrayList<String> telefonos = new ArrayList<>();
    ArrayList<String> correos = new ArrayList<>();
    TextField txtNombre = new TextField();
    TextField txtTelefono = new TextField();
    TextField txtCorreo = new TextField();
    Label lblResultado = new Label("Ingrese los datos");
    @Override
    public void start(Stage stage) {
        Label lblTitulo = new Label("Agenda de contactos");
        txtNombre.setPromptText("Nombre");
        txtTelefono.setPromptText("Teléfono");
        txtCorreo.setPromptText("Correo");
        txtNombre.setMaxWidth(200);
        txtTelefono.setMaxWidth(150);
        txtCorreo.setMaxWidth(200);
        Button btnAgregar = new Button("Agregar");
        Button btnBuscar = new Button("Buscar");
        Button btnEliminar = new Button("Eliminar");
        btnAgregar.setOnAction(e -> agregar());
        btnBuscar.setOnAction(e -> buscar());
        btnEliminar.setOnAction(e -> eliminar());
        lblResultado.setWrapText(true);
        lblResultado.setAlignment(Pos.CENTER);
        VBox root = new VBox(10, lblTitulo, lblResultado, txtNombre, txtTelefono, txtCorreo, btnAgregar, btnBuscar, btnEliminar);
        root.setAlignment(Pos.CENTER);
        Scene scene = new Scene(root, 400, 450);
        stage.setTitle("Ejercicio 6");
        stage.setScene(scene);
        stage.show();
    }
    public void agregar() {
        String nombre = txtNombre.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String correo = txtCorreo.getText().trim();
        if (nombre.isEmpty() || telefono.isEmpty() || correo.isEmpty()) {
            lblResultado.setText("Complete todos los datos");
            return;
        }
        nombres.add(nombre);
        telefonos.add(telefono);
        correos.add(correo);
        txtNombre.clear();
        txtTelefono.clear();
        txtCorreo.clear();
        lblResultado.setText("Contacto agregado");
    }
    public void buscar() {
        int posicion = nombres.indexOf(txtNombre.getText().trim());
        if (posicion == -1) lblResultado.setText("Contacto no encontrado");
        else lblResultado.setText("Nombre: " + nombres.get(posicion) + "\nTeléfono: " + telefonos.get(posicion) + "\nCorreo: " + correos.get(posicion));
    }
    public void eliminar() {
        int posicion = nombres.indexOf(txtNombre.getText().trim());
        if (posicion == -1) {
            lblResultado.setText("Contacto no encontrado");
            return;
        }
        nombres.remove(posicion);
        telefonos.remove(posicion);
        correos.remove(posicion);
        lblResultado.setText("Contacto eliminado");
    }
    public static void main(String[] args) {
        launch();
    }
}
