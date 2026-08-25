package ni.edu.uam.ej16sistemaventas;

import java.util.ArrayList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {
    ArrayList<String> productos = new ArrayList<>();
    ArrayList<Double> precios = new ArrayList<>();
    ArrayList<Integer> cantidades = new ArrayList<>();
    @FXML private TextField txtProducto;
    @FXML private TextField txtPrecio;
    @FXML private TextField txtCantidad;
    @FXML private Label lblResultado;
    @FXML
    public void agregar() {
        try {
            String producto = txtProducto.getText().trim();
            double precio = Double.parseDouble(txtPrecio.getText());
            int cantidad = Integer.parseInt(txtCantidad.getText());
            if (producto.isEmpty() || precio < 0 || cantidad <= 0) {
                lblResultado.setText("Datos inválidos");
                return;
            }
            productos.add(producto);
            precios.add(precio);
            cantidades.add(cantidad);
            txtProducto.clear();
            txtPrecio.clear();
            txtCantidad.clear();
            lblResultado.setText("Producto registrado");
        } catch (Exception e) {
            lblResultado.setText("Ingrese datos válidos");
        }
    }
    @FXML
    public void calcular() {
        if (productos.isEmpty()) {
            lblResultado.setText("No hay productos");
            return;
        }
        double subtotal = 0;
        for (int i = 0; i < productos.size(); i++) subtotal += precios.get(i) * cantidades.get(i);
        double descuento = subtotal * 0.10;
        double iva = (subtotal - descuento) * 0.15;
        double total = subtotal - descuento + iva;
        lblResultado.setText("Subtotal: " + subtotal + "\nDescuento: " + descuento + "\nIVA: " + iva + "\nTotal: " + total);
    }
}