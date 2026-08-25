package ni.edu.uam.ej15colaimpresion;

import java.util.LinkedList;
import java.util.Queue;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {
    Queue<String> documentos = new LinkedList<>();
    @FXML private TextField txtDocumento;
    @FXML private Label lblResultado;
    @FXML
    public void agregar() {
        String documento = txtDocumento.getText().trim();
        if (documento.isEmpty()) {
            lblResultado.setText("Ingrese un documento");
            return;
        }
        documentos.add(documento);
        txtDocumento.clear();
        lblResultado.setText("Documento agregado");
    }
    @FXML
    public void imprimir() {
        if (documentos.isEmpty()) lblResultado.setText("No hay documentos");
        else lblResultado.setText("Imprimiendo: " + documentos.poll());
    }
    @FXML
    public void siguiente() {
        if (documentos.isEmpty()) lblResultado.setText("No hay documentos");
        else lblResultado.setText("Siguiente: " + documentos.peek());
    }
    @FXML
    public void pendientes() {
        lblResultado.setText("Pendientes: " + documentos.size());
    }
}