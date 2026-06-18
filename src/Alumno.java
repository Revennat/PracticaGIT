import java.util.ArrayList;
import java.util.List;

public class Alumno extends Persona{
    private String matricula;
    private List<Materia> ListaM = new ArrayList<>();

    public Alumno(String nombre, String a_paterno, String a_materno, Integer edad, String sexo, String correo, String telefono, String matricula) {
        super(nombre, a_paterno, a_materno, edad, sexo, correo, telefono);
        this.matricula = matricula;
    }

    public void addMaterias(Materia m){
        this.ListaM.add(m);
    }

    public List<Materia> getListaM() {
        return ListaM;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    @Override
    public String toString() {
        return "Alumno{" +
                "matricula='" + matricula + '\'' +
                ", ListaM=" + ListaM +
                ", nombre='" + nombre + '\'' +
                ", a_paterno='" + a_paterno + '\'' +
                ", a_materno='" + a_materno + '\'' +
                ", edad=" + edad +
                ", sexo='" + sexo + '\'' +
                ", correo='" + correo + '\'' +
                ", telefono='" + telefono + '\'' +
                '}';
    }
}
