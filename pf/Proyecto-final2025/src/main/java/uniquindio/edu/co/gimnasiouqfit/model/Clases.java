package uniquindio.edu.co.gimnasiouqfit.model;

import java.util.ArrayList;
import java.util.List;

public class Clases {


    private String nombre, horario;
    private double cupoMaximo;
    private int numeroInscritos;
    private Entrenador entrenador;
    private List<Usuario> listUsuario = new ArrayList<>();



    public Clases(String nombre, String horario, double  cupoMaximo, int numeroInscritos, List<Usuario> listUsuario, Entrenador entrenador) {

        assert cupoMaximo>0;

        listUsuario = new ArrayList<>();
        this.nombre = nombre;
        this.horario = horario;
        this.cupoMaximo = cupoMaximo;
        this.numeroInscritos = numeroInscritos;
        this.listUsuario= new ArrayList<>();
        this.entrenador = entrenador;

    }

    public List<Usuario> getListUsuario() {
        return listUsuario;
    }

    public void setListUsuario(List<Usuario> listUsuario) {
        this.listUsuario = listUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public double getCupoMaximo() {
        return cupoMaximo;
    }

    public void setCupoMaximo(double cupoMaximo) {
        this.cupoMaximo = cupoMaximo;
    }



    public int getNumeroInscritos() {
        return numeroInscritos;
    }

    public void setNumeroInscritos(int numeroInscritos) {
        this.numeroInscritos = numeroInscritos;
    }

    public Entrenador getEntrenador() {
        return entrenador;
    }

    public void setEntrenador(Entrenador entrenador) {
        this.entrenador = entrenador;
    }



    public void agregarUsuario(Usuario usuario) {
        listUsuario.add(usuario);
    }
    public int cantidadObjetosLista(){
        int cantidad = listUsuario.size();
        return cantidad;
    }
    @Override
    public String toString() {
        return "Clases{" +
                "nombre='" + nombre + '\'' +
                ", horario='" + horario + '\'' +
                ", cupoMaximo=" + cupoMaximo +
                ", numeroInscritos=" + numeroInscritos +
                ", entrenador=" + entrenador +
                ", listUsuario=" + listUsuario +
                '}';
    }
}
