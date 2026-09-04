package ni.edu.uam.distribuidoraejercicio.controllers;

import ni.edu.uam.distribuidoraejercicio.dao.ProductoDAO;
import ni.edu.uam.distribuidoraejercicio.models.Producto;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.Optional;

public class InventarioController {

    @FXML private TextField txtCodigo, txtNombre, txtCategoria, txtPrecio, txtExistencia;
    @FXML private TableView<Producto> tablaProductos;
    @FXML private TableColumn<Producto, String> colCodigo, colNombre, colCategoria;
    @FXML private TableColumn<Producto, Double> colPrecio;
    @FXML private TableColumn<Producto, Integer> colExistencia;
    @FXML private Label lblEstado;

    private ProductoDAO productoDAO;

    @FXML
    public void initialize() {
        productoDAO = new ProductoDAO();

        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colCategoria.setCellValueFactory(new PropertyValueFactory<>("categoria"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        colExistencia.setCellValueFactory(new PropertyValueFactory<>("existencia"));

        tablaProductos.setItems(productoDAO.obtenerTodos());
        crearMenuContextual();
    }

    private void crearMenuContextual() {
        ContextMenu menuContextual = new ContextMenu();

        MenuItem itemEditar = new MenuItem("Editar producto");
        itemEditar.setOnAction(e -> editarProducto());

        MenuItem itemEliminar = new MenuItem("Eliminar producto");
        itemEliminar.setOnAction(e -> eliminarProducto());

        MenuItem itemDetalle = new MenuItem("Ver detalle");
        itemDetalle.setOnAction(e -> verDetalle());

        menuContextual.getItems().addAll(itemEditar, itemEliminar, itemDetalle);
        tablaProductos.setContextMenu(menuContextual);
    }

    @FXML
    private void nuevo() {
        txtCodigo.clear();
        txtNombre.clear();
        txtCategoria.clear();
        txtPrecio.clear();
        txtExistencia.clear();
        tablaProductos.getSelectionModel().clearSelection();
        lblEstado.setText("Listo para nuevo registro.");
    }

    @FXML
    private void guardar() {
        try {
            String codigo = txtCodigo.getText();
            String nombre = txtNombre.getText();
            String categoria = txtCategoria.getText();
            double precio = Double.parseDouble(txtPrecio.getText());
            int existencia = Integer.parseInt(txtExistencia.getText());

            Producto seleccionado = tablaProductos.getSelectionModel().getSelectedItem();

            if (seleccionado == null) {
                Producto nuevoProducto = new Producto(codigo, nombre, categoria, precio, existencia);
                productoDAO.crear(nuevoProducto);
                lblEstado.setText("Producto guardado correctamente.");
            } else {
                seleccionado.setCodigo(codigo);
                seleccionado.setNombre(nombre);
                seleccionado.setCategoria(categoria);
                seleccionado.setPrecio(precio);
                seleccionado.setExistencia(existencia);

                productoDAO.actualizar(seleccionado);
                tablaProductos.refresh();
                lblEstado.setText("Producto editado correctamente.");
            }
            nuevo();
        } catch (NumberFormatException e) {
            lblEstado.setText("Error: Revise que el precio y existencia sean números.");
        }
    }

    @FXML
    private void editarProducto() {
        Producto seleccionado = tablaProductos.getSelectionModel().getSelectedItem();
        if (seleccionado != null) {
            txtCodigo.setText(seleccionado.getCodigo());
            txtNombre.setText(seleccionado.getNombre());
            txtCategoria.setText(seleccionado.getCategoria());
            txtPrecio.setText(String.valueOf(seleccionado.getPrecio()));
            txtExistencia.setText(String.valueOf(seleccionado.getExistencia()));
            lblEstado.setText("Editando producto: " + seleccionado.getNombre());
        } else {
            mostrarAlertaError("Debe seleccionar un producto de la tabla para editar.");
        }
    }

    @FXML
    private void eliminarProducto() {
        Producto seleccionado = tablaProductos.getSelectionModel().getSelectedItem();
        if (seleccionado != null) {
            Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
            alerta.setTitle("Confirmar");
            alerta.setHeaderText("Eliminar producto");
            alerta.setContentText("¿Seguro que desea eliminar: " + seleccionado.getNombre() + "?");

            Optional<ButtonType> resultado = alerta.showAndWait();
            if (resultado.isPresent() && resultado.get() == ButtonType.OK) {
                productoDAO.eliminar(seleccionado);
                lblEstado.setText("Producto eliminado.");
                nuevo();
            }
        } else {
            mostrarAlertaError("Debe seleccionar un producto de la tabla para eliminar.");
        }
    }

    @FXML
    private void verDetalle() {
        Producto seleccionado = tablaProductos.getSelectionModel().getSelectedItem();
        if (seleccionado != null) {
            Alert alerta = new Alert(Alert.AlertType.INFORMATION);
            alerta.setTitle("Detalle del Producto");
            alerta.setHeaderText("Información de " + seleccionado.getNombre());
            alerta.setContentText(
                    "Código: " + seleccionado.getCodigo() + "\n" +
                            "Categoría: " + seleccionado.getCategoria() + "\n" +
                            "Precio: C$ " + seleccionado.getPrecio() + "\n" +
                            "Existencia: " + seleccionado.getExistencia() + " unidades"
            );
            alerta.showAndWait();
        } else {
            mostrarAlertaError("Debe seleccionar un producto de la tabla para ver el detalle.");
        }
    }

    @FXML
    private void salir() {
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        alerta.setTitle("Salir");
        alerta.setHeaderText(null);
        alerta.setContentText("¿Está seguro que desea salir de la aplicación?");
        if (alerta.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            Platform.exit();
        }
    }

    @FXML
    private void limpiar() {
        nuevo();
    }

    private void mostrarAlertaError(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.WARNING);
        alerta.setTitle("Atención");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
        lblEstado.setText("Acción cancelada: Sin selección.");
    }
}