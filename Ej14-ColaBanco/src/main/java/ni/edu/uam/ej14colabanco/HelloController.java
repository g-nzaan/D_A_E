package ni.edu.uam.ej14colabanco;

import java.util.LinkedList;
import java.util.Queue;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class HelloController {
    Queue<Integer> turnos = new LinkedList<>();
    int numeroTurno = 1;
    @FXML private Label lblResultado;
    @FXML
    public void generar() {
        turnos.add(numeroTurno);
        lblResultado.setText("Turno generado: " + numeroTurno);
        numeroTurno++;
    }
    @FXML
    public void llamar() {
        if (turnos.isEmpty()) lblResultado.setText("No hay turnos");
        else lblResultado.setText("Llamando turno: " + turnos.poll());
    }
    @FXML
    public void siguiente() {
        if (turnos.isEmpty()) lblResultado.setText("No hay turnos");
        else lblResultado.setText("Siguiente: " + turnos.peek());
    }
    @FXML
    public void pendientes() {
        lblResultado.setText("Clientes pendientes: " + turnos.size());
    }
}
