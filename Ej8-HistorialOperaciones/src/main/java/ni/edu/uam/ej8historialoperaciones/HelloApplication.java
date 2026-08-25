package ni.edu.uam.ej8historialoperaciones;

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
    ArrayList<String> historial = new ArrayList<>();
    TextField txtNumero1 = new TextField();
    TextField txtNumero2 = new TextField();
    Label lblResultado = new Label("Ingrese dos números");
    @Override
    public void start(Stage stage) {
        Label lblTitulo = new Label("Historial de operaciones");
        txtNumero1.setPromptText("Número 1");
        txtNumero2.setPromptText("Número 2");
        txtNumero1.setMaxWidth(100);
        txtNumero2.setMaxWidth(100);
        Button btnSumar = new Button("Sumar");
        Button btnRestar = new Button("Restar");
        Button btnMultiplicar = new Button("Multiplicar");
        Button btnDividir = new Button("Dividir");
        Button btnHistorial = new Button("Ver historial");
        btnSumar.setOnAction(e -> operar("+"));
        btnRestar.setOnAction(e -> operar("-"));
        btnMultiplicar.setOnAction(e -> operar("*"));
        btnDividir.setOnAction(e -> operar("/"));
        btnHistorial.setOnAction(e -> mostrarHistorial());
        lblResultado.setWrapText(true);
        lblResultado.setAlignment(Pos.CENTER);
        VBox root = new VBox(10, lblTitulo, lblResultado, txtNumero1, txtNumero2, btnSumar, btnRestar, btnMultiplicar, btnDividir, btnHistorial);
        root.setAlignment(Pos.CENTER);
        Scene scene = new Scene(root, 400, 500);
        stage.setTitle("Ejercicio 8");
        stage.setScene(scene);
        stage.show();
    }
    public void operar(String signo) {
        try {
            double numero1 = Double.parseDouble(txtNumero1.getText());
            double numero2 = Double.parseDouble(txtNumero2.getText());
            double resultado = 0;
            if (signo.equals("+")) resultado = numero1 + numero2;
            if (signo.equals("-")) resultado = numero1 - numero2;
            if (signo.equals("*")) resultado = numero1 * numero2;
            if (signo.equals("/")) {
                if (numero2 == 0) {
                    lblResultado.setText("No se puede dividir entre cero");
                    return;
                }
                resultado = numero1 / numero2;
            }
            String operacion = numero1 + " " + signo + " " + numero2 + " = " + resultado;
            historial.add(operacion);
            lblResultado.setText(operacion);
        } catch (Exception e) {
            lblResultado.setText("Ingrese números válidos");
        }
    }
    public void mostrarHistorial() {
        if (historial.isEmpty()) {
            lblResultado.setText("No hay operaciones");
            return;
        }
        String texto = "";
        for (String operacion : historial) texto += operacion + "\n";
        lblResultado.setText(texto);
    }
    public static void main(String[] args) {
        launch();
    }
}
