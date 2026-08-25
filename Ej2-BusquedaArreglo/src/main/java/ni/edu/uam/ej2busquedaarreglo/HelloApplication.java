package ni.edu.uam.ej2busquedaarreglo;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.io.IOException;

public class HelloApplication extends Application {
    TextField txtNumero = new TextField();
    TextField txtBuscar = new TextField();
    Label lblResultado = new Label();
    int[] numeros = new int[10];
    int posicion = 0;

    public void start(Stage stage) {
        Label titulo = new Label("Búsqueda en arreglo");
        txtNumero.setMaxWidth(100);
        txtBuscar.setMaxWidth(100);

        Button agregar = new Button("Agregar");
        Button buscar = new Button("Buscar");

        agregar.setOnAction(e -> agregar());
        buscar.setOnAction(e -> buscar());

        VBox root = new VBox(10, titulo, new Label("Número:"), txtNumero,
                agregar, new Label("Buscar:"), txtBuscar, buscar, lblResultado);
        root.setAlignment(Pos.CENTER);

        stage.setScene(new Scene(root, 400, 400));
        stage.setTitle("Ejercicio 2");
        stage.show();
    }

    public void agregar() {
        try {
            if (posicion < 10) {
                numeros[posicion] = Integer.parseInt(txtNumero.getText());
                posicion++;
                txtNumero.clear();
                lblResultado.setText("Número agregado");
            } else {
                lblResultado.setText("Arreglo lleno");
            }
        } catch (Exception e) {
            lblResultado.setText("Ingrese un número válido");
        }
    }

    public void buscar() {
        try {
            int buscar = Integer.parseInt(txtBuscar.getText());
            int cantidad = 0;
            String posiciones = "";

            for (int i = 0; i < posicion; i++) {
                if (numeros[i] == buscar) {
                    cantidad++;
                    posiciones += i + " ";
                }
            }

            if (cantidad > 0)
                lblResultado.setText("Existe\nPosiciones: " + posiciones +
                        "\nVeces: " + cantidad);
            else
                lblResultado.setText("El número no existe");
        } catch (Exception e) {
            lblResultado.setText("Ingrese un número válido");
        }
    }
}