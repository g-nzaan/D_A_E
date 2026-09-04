package ni.edu.uam.registropaciente;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.image.Image;
import ni.edu.uam.registropaciente.dao.PatientDAO;
import ni.edu.uam.registropaciente.models.Patient;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class PatientController {

    PatientDAO patients = new PatientDAO();

    @FXML
    private Label lblTitulo;

    @FXML
    private TextField txtNombres;

    @FXML
    private TextField txtApellidos;

    @FXML
    private Label lblContador;

    @FXML
    private RadioButton rbMasculino;

    @FXML
    private RadioButton rbFemenino;

    @FXML
    private ListView<Patient> lvPacientes;

    private ToggleGroup opcionesSexo;
    private ObservableList<Patient> listaReactivaPacientes;

    @FXML
    public void initialize() {
        opcionesSexo = new ToggleGroup();
        rbMasculino.setToggleGroup(opcionesSexo);
        rbFemenino.setToggleGroup(opcionesSexo);

        listaReactivaPacientes = FXCollections.observableArrayList(patients.listarPatients());
        lvPacientes.setItems(listaReactivaPacientes);
        lvPacientes.setVisible(false);
    }



    @FXML
    protected void agregarOnClick() {
        leerDatos();
        cantidadPatient();
        limpiarCampos();
    }

    @FXML
    protected void limpiarOnClick() {
        limpiarCampos();
    }

    @FXML
    protected void mostrarOnClick() {
        lvPacientes.setVisible(true);
        actualizarListView();
    }

    private void leerDatos(){
        String nombres = txtNombres.getText();
        String apellidos = txtApellidos.getText();
        String sexoSeleccionado = "";
        if (rbMasculino.isSelected()) {sexoSeleccionado = "Masculino";} else if (rbFemenino.isSelected()) {sexoSeleccionado = "Femenino";}
        Patient patient = new Patient(nombres, apellidos, sexoSeleccionado);
        agregarPatient(patient);
    }

    private void agregarPatient(Patient patient){patients.agregarPatient(patient);}

    private void cantidadPatient() {
        lblContador.setText(String.valueOf(patients.listarPatients().size()));
    }

    private void actualizarListView() {
        listaReactivaPacientes.setAll(patients.listarPatients());
    }

    private void limpiarCampos(){
        txtNombres.clear();
        txtApellidos.clear();
        rbMasculino.setSelected(true);
        txtNombres.requestFocus();
    }
}