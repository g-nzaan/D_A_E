package ni.edu.uam.ej4estadisticasnotas;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class HelloApplication extends Application {
    double[] notas = new double[10];
    int posicion = 0;
    TextField txtNota = new TextField();
    Label lblResultado = new Label("Ingrese 10 notas");
    @Override
    public void start(Stage stage) {
        Label lblTitulo = new Label("Estadísticas de notas");
        txtNota.setMaxWidth(100);
        Button btnAgregar = new Button("Agregar");
        Button btnCalcular = new Button("Calcular");
        btnAgregar.setOnAction(e -> agregar());
        btnCalcular.setOnAction(e -> calcular());
        lblResultado.setWrapText(true);
        lblResultado.setAlignment(Pos.CENTER);
        VBox root = new VBox(10, lblTitulo, txtNota, btnAgregar, btnCalcular, lblResultado);
        root.setAlignment(Pos.CENTER);
        Scene scene = new Scene(root, 400, 300);
        stage.setTitle("Ejercicio 4");
        stage.setScene(scene);
        stage.show();
    }
    public void agregar() {
        try {
            double nota = Double.parseDouble(txtNota.getText());
            if (nota < 0 || nota > 100) {
                lblResultado.setText("La nota debe estar entre 0 y 100");
                return;
            }
            if (posicion >= 10) {
                lblResultado.setText("Ya ingresó 10 notas");
                return;
            }
            notas[posicion] = nota;
            posicion++;
            txtNota.clear();
            lblResultado.setText("Nota agregada: " + posicion + "/10");
        } catch (Exception e) {
            lblResultado.setText("Ingrese una nota válida");
        }
    }
    public void calcular() {
        if (posicion < 10) {
            lblResultado.setText("Debe ingresar las 10 notas");
            return;
        }
        double suma = 0;
        double mayor = notas[0];
        double menor = notas[0];
        int aprobados = 0;
        int reprobados = 0;
        for (int i = 0; i < 10; i++) {
            suma += notas[i];
            if (notas[i] > mayor) mayor = notas[i];
            if (notas[i] < menor) menor = notas[i];
            if (notas[i] >= 60) aprobados++;
            else reprobados++;
        }
        lblResultado.setText("Promedio: " + suma / 10 + "\nMayor: " + mayor + "\nMenor: " + menor + "\nAprobados: " + aprobados + "\nReprobados: " + reprobados);
    }
    public static void main(String[] args) {
        launch();
    }
}
