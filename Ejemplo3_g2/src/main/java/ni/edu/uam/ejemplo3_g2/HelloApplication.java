package ni.edu.uam.ejemplo3_g2;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        VBox root = new VBox();
        root.setPadding(new Insets(30));
        root.setSpacing(15);
        root.setAlignment(Pos.TOP_CENTER);

        Scene scene = new Scene(root,800,600);
        stage.setTitle("Seguro social y bono");
        stage.setScene(scene);
        stage.show();

        Label lblTitle = new Label("Conoce tu seguro social y aumento");
        lblTitle.setFont(Font.font(20));

        Label lblSalario = new Label("Ingresa tu salario (bruto)");

        Label lblResultado = new Label("Resultado");

        TextField tfSalario = new TextField();

        Label lblBono = new Label("Bono correspondiente");

        Label lblResultadoA = new Label();

        Button btnResultado = new Button("Calcular");

        root.getChildren().addAll(lblTitle, lblSalario, tfSalario, lblResultado, lblBono, lblResultadoA, btnResultado);

        btnResultado.setOnAction(event -> {
            try {
                int salario = Integer.parseInt(tfSalario.getText());
                double Resultado = salario * 0.07;
                lblResultado.setText(String.format("%.2f", Resultado));

                if (salario < 12000) {
                    lblResultadoA.setText(String.valueOf(12000 * 0.10));
                }
                else if (salario >= 12000 && salario <= 20000) {
                    lblResultadoA.setText(String.valueOf(12000 * 0.05));
                }
                else if (salario > 20000) {
                    lblResultadoA.setText(String.valueOf(12000 * 0.03));
                }
            } catch (NumberFormatException e){}
        });
    }
}
