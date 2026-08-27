package ni.edu.uam.registropaciente.models;

public class Patient {

    private String nombres;
    private String apellidos;
    private String sexo;

    public Patient() {
    }

    public Patient(String nombres, String apellidos, String sexo) {
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.sexo = sexo;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String Sexo) {
        this.sexo = sexo;
    }

    @Override
    public String toString() {
        return nombres + " " + apellidos + " (" + sexo + ")";
    }

}
