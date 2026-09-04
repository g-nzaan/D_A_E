package ni.edu.uam.distribuidoraejercicio.dao;

import ni.edu.uam.distribuidoraejercicio.interfaces.CRUD;
import ni.edu.uam.distribuidoraejercicio.models.Producto;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class ProductoDAO implements CRUD<Producto> {

    private ObservableList<Producto> listaProductos;

    public ProductoDAO() {
        listaProductos = FXCollections.observableArrayList();
    }

    @Override
    public void crear(Producto p) {
        listaProductos.add(p);
    }

    @Override
    public void actualizar(Producto p) {
        int index = listaProductos.indexOf(p);
        if (index >= 0) {
            listaProductos.set(index, p);
        }
    }

    @Override
    public void eliminar(Producto p) {
        listaProductos.remove(p);
    }

    @Override
    public ObservableList<Producto> obtenerTodos() {
        return listaProductos;
    }
}