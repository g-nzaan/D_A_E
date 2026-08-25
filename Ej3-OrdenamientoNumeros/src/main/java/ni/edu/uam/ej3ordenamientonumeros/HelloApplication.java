package ni.edu.uam.ej3ordenamientonumeros;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class HelloApplication extends Application {
    int[] numeros = new int[10];
    int posicion = 0;
    TextField txtNumero = new TextField();
    Label lblResultado = new Label("Ingrese 10 números");
    @Override
    public void start(Stage stage) {
        Label lblTitulo = new Label("Ordenamiento de números");
        txtNumero.setMaxWidth(100);
        Button btnAgregar = new Button("Agregar");
        Button btnOrdenar = new Button("Ordenar");
        btnAgregar.setOnAction(e -> agregar());
        btnOrdenar.setOnAction(e -> ordenar());
        lblResultado.setWrapText(true);
        lblResultado.setAlignment(Pos.CENTER);
        VBox root = new VBox(10, lblTitulo, txtNumero, btnAgregar, btnOrdenar, lblResultado);
        root.setAlignment(Pos.CENTER);
        Scene scene = new Scene(root, 400, 300);
        stage.setTitle("Ejercicio 3");
        stage.setScene(scene);
        stage.show();
    }
    public void agregar() {
        try {
            if (posicion >= 10) {
                lblResultado.setText("Ya ingresó 10 números");
                return;
            }
            numeros[posicion] = Integer.parseInt(txtNumero.getText());
            posicion++;
            txtNumero.clear();
            lblResultado.setText("Número agregado: " + posicion + "/10");
        } catch (Exception e) {
            lblResultado.setText("Ingrese un número válido");
        }
    }
    public void ordenar() {
        if (posicion < 10) {
            lblResultado.setText("Ingrese los 10 números");
            return;
        }
        String original = "";
        for (int i = 0; i < 10; i++) original += numeros[i] + " ";
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9 - i; j++) {
                if (numeros[j] > numeros[j + 1]) {
                    int temporal = numeros[j];
                    numeros[j] = numeros[j + 1];
                    numeros[j + 1] = temporal;
                }
            }
        }
        String ordenado = "";
        for (int i = 0; i < 10; i++) ordenado += numeros[i] + " ";
        lblResultado.setText("Original:\n" + original + "\nOrdenado:\n" + ordenado);
    }
    public static void main(String[] args) {
        launch();
    }
}