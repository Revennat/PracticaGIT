import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Grupo {
    private String grado;
    private String seccion;
    private String turno;
    private List<Alumno> ListaA = new ArrayList<>();

    public List<Alumno> getListaA() {
        return ListaA;
    }

    public void addAlumno(Alumno a){

        this.ListaA.add(a);

    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Grupo grupo = (Grupo) o;
        return Objects.equals(grado, grupo.grado) && Objects.equals(seccion, grupo.seccion) && Objects.equals(turno, grupo.turno);
    }

    @Override
    public int hashCode() {
        return Objects.hash(grado, seccion, turno);
    }

    public Grupo() {
    }

    public Grupo(String grado, String seccion, String turno) {
        this.grado = grado;
        this.seccion = seccion;
        this.turno = turno;
    }

    public String getGrado() {
        return grado;
    }

    public void setGrado(String grado) {
        this.grado = grado;
    }

    public String getSeccion() {
        return seccion;
    }

    public void setSeccion(String seccion) {
        this.seccion = seccion;
    }

    public String getTurno() {
        return turno;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }

    @Override
    public String toString() {
        return "Grupo{" +
                "grado='" + grado + '\'' +
                ", seccion='" + seccion + '\'' +
                ", turno='" + turno + '\'' +
                '}';
    }
}
