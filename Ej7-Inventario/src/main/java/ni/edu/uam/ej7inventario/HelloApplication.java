package ni.edu.uam.ej7inventario;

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
    ArrayList<Double> precios = new ArrayList<>();
    ArrayList<Integer> cantidades = new ArrayList<>();
    TextField txtNombre = new TextField();
    TextField txtPrecio = new TextField();
    TextField txtCantidad = new TextField();
    Label lblResultado = new Label("Ingrese un producto");
    @Override
    public void start(Stage stage) {
        Label lblTitulo = new Label("Inventario");
        txtNombre.setPromptText("Producto");
        txtPrecio.setPromptText("Precio");
        txtCantidad.setPromptText("Cantidad");
        txtNombre.setMaxWidth(200);
        txtPrecio.setMaxWidth(100);
        txtCantidad.setMaxWidth(100);
        Button btnAgregar = new Button("Agregar");
        Button btnBuscar = new Button("Buscar");
        Button btnModificar = new Button("Modificar cantidad");
        Button btnEliminar = new Button("Eliminar");
        Button btnTotal = new Button("Valor total");
        btnAgregar.setOnAction(e -> agregar());
        btnBuscar.setOnAction(e -> buscar());
        btnModificar.setOnAction(e -> modificar());
        btnEliminar.setOnAction(e -> eliminar());
        btnTotal.setOnAction(e -> calcularTotal());
        lblResultado.setWrapText(true);
        lblResultado.setAlignment(Pos.CENTER);
        VBox root = new VBox(10, lblTitulo, txtNombre, txtPrecio, txtCantidad, btnAgregar, btnBuscar, btnModificar, btnEliminar, btnTotal, lblResultado);
        root.setAlignment(Pos.CENTER);
        Scene scene = new Scene(root, 400, 550);
        stage.setTitle("Ejercicio 7");
        stage.setScene(scene);
        stage.show();
    }
    public void agregar() {
        try {
            String nombre = txtNombre.getText().trim();
            double precio = Double.parseDouble(txtPrecio.getText());
            int cantidad = Integer.parseInt(txtCantidad.getText());
            if (nombre.isEmpty() || precio < 0 || cantidad < 0) {
                lblResultado.setText("Datos inválidos");
                return;
            }
            nombres.add(nombre);
            precios.add(precio);
            cantidades.add(cantidad);
            txtNombre.clear();
            txtPrecio.clear();
            txtCantidad.clear();
            lblResultado.setText("Producto agregado");
        } catch (Exception e) {
            lblResultado.setText("Ingrese datos válidos");
        }
    }
    public void buscar() {
        int posicion = nombres.indexOf(txtNombre.getText().trim());
        if (posicion == -1) lblResultado.setText("Producto no encontrado");
        else lblResultado.setText("Producto: " + nombres.get(posicion) + "\nPrecio: " + precios.get(posicion) + "\nCantidad: " + cantidades.get(posicion));
    }
    public void modificar() {
        try {
            int posicion = nombres.indexOf(txtNombre.getText().trim());
            int cantidad = Integer.parseInt(txtCantidad.getText());
            if (posicion == -1) {
                lblResultado.setText("Producto no encontrado");
                return;
            }
            if (cantidad < 0) {
                lblResultado.setText("Cantidad inválida");
                return;
            }
            cantidades.set(posicion, cantidad);
            lblResultado.setText("Cantidad modificada");
        } catch (Exception e) {
            lblResultado.setText("Ingrese una cantidad válida");
        }
    }
    public void eliminar() {
        int posicion = nombres.indexOf(txtNombre.getText().trim());
        if (posicion == -1) {
            lblResultado.setText("Producto no encontrado");
            return;
        }
        nombres.remove(posicion);
        precios.remove(posicion);
        cantidades.remove(posicion);
        lblResultado.setText("Producto eliminado");
    }
    public void calcularTotal() {
        double total = 0;
        for (int i = 0; i < nombres.size(); i++) total += precios.get(i) * cantidades.get(i);
        lblResultado.setText("Valor total: " + total);
    }
    public static void main(String[] args) {
        launch();
    }
}
