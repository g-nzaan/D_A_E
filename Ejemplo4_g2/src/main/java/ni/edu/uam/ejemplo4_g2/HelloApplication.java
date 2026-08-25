package ni.edu.uam.ejemplo4_g2;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import java.util.ArrayList;

public class HelloApplication extends Application {

    private ArrayList<Double> salarios = new ArrayList<>();

    @Override
    public void start(Stage stage) {
        VBox root = new VBox(15);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(40));

        Label lblNPrinc = new Label("Estadística Descriptiva");
        lblNPrinc.setFont(Font.font(20));
        Label lblNSalarios = new Label("Ingresa la cantidad de salarios");
        TextField tfCantidad = new TextField();
        Label lblSalario = new Label("Ingresa el salario correspondiente");
        TextField tfSalario = new TextField();
        Button btnAgregar = new Button("Agregar Salario");
        Label lblMensaje = new Label();
        Label lblResultados = new Label();

        root.getChildren().addAll(lblNPrinc, lblNSalarios, tfCantidad, lblSalario, tfSalario, btnAgregar, lblMensaje, lblResultados);

        btnAgregar.setOnAction(e -> {
            try {
                int n = Integer.parseInt(tfCantidad.getText());
                double salarioActual = Double.parseDouble(tfSalario.getText());

                salarios.add(salarioActual);
                tfSalario.setText("");

                if (salarios.size() < n) {
                    lblMensaje.setText("Faltan: " + (n - salarios.size()));
                } else {
                    btnAgregar.setDisable(true);
                    tfCantidad.setDisable(true);
                    tfSalario.setDisable(true);
                    lblMensaje.setText("Listo");

                    double max = salarios.get(0);
                    double min = salarios.get(0);
                    double suma = 0;

                    for (int i = 0; i < salarios.size(); i++) {
                        double actual = salarios.get(i);

                        if (actual > max) {
                            max = actual;
                        }
                        if (actual < min) {
                            min = actual;
                        }
                        suma = suma + actual;
                    }

                    double promedio = suma / n;

                    double moda = salarios.get(0);
                    int maxRepeticiones = 0;

                    for (int i = 0; i < salarios.size(); i++) {
                        int repeticiones = 0;
                        for (int j = 0; j < salarios.size(); j++) {
                            if (salarios.get(i).equals(salarios.get(j))) {
                                repeticiones++;
                            }
                        }
                        if (repeticiones > maxRepeticiones) {
                            maxRepeticiones = repeticiones;
                            moda = salarios.get(i);
                        }
                    }

                    lblResultados.setText("Más alto: " + max + "\n" +
                            "Más bajo: " + min + "\n" +
                            "Promedio: " + promedio + "\n" +
                            "Moda: " + moda);
                }
            } catch (Exception ex) {
                lblMensaje.setText("Ingresa números válidos");
            }
        });

        Scene scene = new Scene(root, 500, 500);
        stage.setScene(scene);
        stage.show();
    }
}