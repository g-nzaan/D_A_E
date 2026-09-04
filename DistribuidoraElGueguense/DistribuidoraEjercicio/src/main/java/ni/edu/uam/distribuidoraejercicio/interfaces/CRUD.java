package ni.edu.uam.distribuidoraejercicio.interfaces;

import javafx.collections.ObservableList;

public interface CRUD<T> {
    void crear(T t);
    void actualizar(T t);
    void eliminar(T t);
    ObservableList<T> obtenerTodos();
}