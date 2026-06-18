import java.util.ArrayList;
import java.util.List;

public class Universidad {
    private String nombre;
    private String direccion;
    private List<Grupo> listaG = new ArrayList<>();

    public Universidad() {
    }

    public void addGrupo(Grupo g){
        listaG.add(g);
    }


    public List<Grupo> getListaG() {
        return listaG;
    }

    public void setListaG(List<Grupo> listaG) {
        this.listaG = listaG;
    }

    public Universidad(String nombre, String direccion) {
        this.nombre = nombre;
        this.direccion = direccion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }


}
