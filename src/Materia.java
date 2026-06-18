public class Materia {
    private Integer calif;
    private String nombre;
    private Profesor profesor;

    public Materia() {
    }

    public Materia(String nombre, Profesor profesor) {
        this.nombre = nombre;
        this.profesor = profesor;
    }

    public Materia(Integer calif, String nombre, Profesor profesor) {
        this.calif = calif;
        this.nombre = nombre;
        this.profesor = profesor;
    }

    public Integer getCalif() {
        return calif;
    }
    public void setCalif(Integer calif) {
        this.calif = calif;
    }
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Profesor getProfesor() {
        return profesor;
    }

    public void setProfesor(Profesor profesor) {
        this.profesor = profesor;
    }

    @Override
    public String toString() {
        return "Materia{" +
                "calif=" + calif +
                ", nombre='" + nombre + '\'' +
                ", profesor=" + profesor +
                '}';
    }
}
