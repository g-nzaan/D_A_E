package ni.edu.uam.registropaciente;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import ni.edu.uam.registropaciente.dao.PatientDAO;
import ni.edu.uam.registropaciente.models.Patient;

public class PatientController {

    PatientDAO patients = new PatientDAO();

    @FXML
    private TextField txtNombres;

    @FXML
    private TextField txtApellidos;

    @FXML
    private Label lblContador;

    @FXML
    protected void agregarOnClick() {
        leerDatos();
        cantidadPatient();
        limpiarCampos();
    }

    private void leerDatos(){
        String nombres = txtNombres.getText();
        String apellidos = txtApellidos.getText();
        Patient patient = new Patient(nombres, apellidos);
        agregarPatient(patient);
    }

    private void agregarPatient(Patient patient){patients.agregarPatient(patient);}

    private void cantidadPatient() {
        lblContador.setText(String.valueOf(patients.listarPatients().size()));
    }

    private void limpiarCampos(){
        txtNombres.clear();
        txtApellidos.clear();
        txtNombres.requestFocus();
    }
}
