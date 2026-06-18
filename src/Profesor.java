public class Profesor extends Persona{
    private String especialidad;

    public Profesor() {
    }

    public Profesor(String nombre, String a_paterno, String a_materno, Integer edad, String sexo, String correo, String telefono, String especialidad) {
        super(nombre, a_paterno, a_materno, edad, sexo, correo, telefono);
        this.especialidad = especialidad;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    @Override
    public String toString() {
        return "Profesor{" +
                "nombre='" + nombre + '\'' +
                ", a_paterno='" + a_paterno + '\'' +
                ", a_materno='" + a_materno + '\'' +
                ", edad=" + edad +
                ", sexo='" + sexo + '\'' +
                ", correo='" + correo + '\'' +
                ", telefono='" + telefono + '\'' +
                ", especialidad='" + especialidad + '\'' +
                '}';
    }
}
