package ni.edu.uam.registropaciente;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import java.io.IOException;

public class LoginController {

    @FXML
    private TextField txtUsuario;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private Label lblError;

    @FXML
    private Button btnIngresar;

    @FXML
    protected void onIngresarClick(ActionEvent event) {
        String usuario = txtUsuario.getText().trim();
        String password = txtPassword.getText();

        if (usuario.equals("admin") && password.equals("1234")) {
            try {
                FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("patient-view.fxml"));
                Scene scene = new Scene(fxmlLoader.load());

                Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                stage.setTitle("Registro de Pacientes");
                stage.setScene(scene);
                stage.show();
            } catch (IOException e) {
                lblError.setText("Error al cargar el formulario de pacientes.");
                e.printStackTrace();
            }
        } else {
            lblError.setText("Usuario o contraseña incorrectos");
        }

    }
}