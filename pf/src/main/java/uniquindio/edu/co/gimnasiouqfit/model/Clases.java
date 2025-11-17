package uniquindio.edu.co.gimnasiouqfit.model;

import java.util.ArrayList;
import java.util.List;

public class Clases {


    private String nombre, horario;
    private int cupoMaximo, numeroInscritos;
    private Entrenador entrenador;
    private List<Usuario> listUsuario = new ArrayList<>();


    /**
     * constuctor de la clase clases
     * @param nombre de la clase
     * @param horario de la clase
     * @param cupoMaximo de la clase
     * @param numeroInscritos
     * @param listUsuario
     * @param entrenador
     */
    public Clases(String nombre, String horario, int cupoMaximo, int numeroInscritos, List<Usuario> listUsuario, Entrenador entrenador) {
        listUsuario = new ArrayList<>();
        this.nombre = nombre;
        this.horario = horario;
        this.cupoMaximo = cupoMaximo;
        this.numeroInscritos = numeroInscritos;
        this.listUsuario= new ArrayList<>();
        this.entrenador = entrenador;

    }

    /**
     *  metodo para obtener una lista de usuarios
     * @return listusuarios
     */
    public List<Usuario> getListUsuario() {
        return listUsuario;
    }

    /**
     * Metodo que permite modificar una lista de usuarios
     * @param listUsuario
     */
    public void setListUsuario(List<Usuario> listUsuario) {
        this.listUsuario = listUsuario;
    }

    /**
     * metodo para obtener un nombre
     * @return nombre
     */
    public String getNombre() {
        return nombre;
    }

    /**
     *  Metodo que permite modificar un nombre
     * @param nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * metodo para obtener un horario
     * @return horario
     */
    public String getHorario() {
        return horario;
    }

    /**
     * Metodo que permite modificar un horario
     * @param horario
     */
    public void setHorario(String horario) {
        this.horario = horario;
    }

    /**
     * metodo para obtener el cupo maximo
     * @return cupo maximo
     */
    public int getCupoMaximo() {
        return cupoMaximo;
    }

    /**
     * Metodo que permite modificar cupo maximo
     * @param cupoMaximo
     */
    public void setCupoMaximo(int cupoMaximo) {
        this.cupoMaximo = cupoMaximo;
    }


    /**
     * metodo para obtener  numeros inscritos
     * @return numeros inscritos
     */
    public int getNumeroInscritos() {
        return numeroInscritos;
    }

    /**
     * Metodo que permite modificar los numeros inscritos
     * @param numeroInscritos
     */
    public void setNumeroInscritos(int numeroInscritos) {
        this.numeroInscritos = numeroInscritos;
    }

    /**
     *  metodo para obtener entrenador
     * @return entrenador
     */
    public Entrenador getEntrenador() {
        return entrenador;
    }

    /**
     * Metodo que permite modificar entrenador
     * @param entrenador
     */
    public void setEntrenador(Entrenador entrenador) {
        this.entrenador = entrenador;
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

    public void agregarUsuario(Estudiante estudiante) {
    }

    public int cantidadObjetosLista(){
        int cantidad = listUsuario.size();
        return cantidad;
    }
}
