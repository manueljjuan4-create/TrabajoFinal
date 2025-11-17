package uniquindio.edu.co.gimnasiouqfit.model;

import java.util.ArrayList;
import java.util.List;

public class Administrador extends Empleado implements ICalcularAsistencia {

    private String correo, contrasena;

    private List<Entrenador> listEntrenadores;
    private List<Clases> listClases;
    private List<Usuario> listUsuarios;

    /**
     * metodo constructor de la clase administrador
     * @param nombre del administrador
     * @param id del administrador
     * @param telefono del administrador
     * @param sueldo del administrador
     * @param correo del administrador
     * @param contrasena del administrador
     * @param listEntrenadores
     * @param listClases
     * @param listUsuarios
     */
    public Administrador(String nombre, String id, String telefono, double sueldo, String correo, String contrasena, List<Entrenador> listEntrenadores,  List<Clases> listClases, List<Usuario> listUsuarios) {
        super(nombre, id, telefono, sueldo);
        this.correo = correo;
        this.contrasena = contrasena;
        this.listEntrenadores = new ArrayList<>();
       this.listClases = new ArrayList<>();
       this.listUsuarios = new ArrayList<>();
    }

    /**
     * metodo para obtener el nombre del administrador
     * @return nombre
     */
    public String getCorreo() {
        return correo;
    }

    /**
     * Metodo que permite modificar el correo de una persona
     * @param correo
     */
    public void setCorreo(String correo) {
        this.correo = correo;
    }

    /**
     * metodo para obtener la contraseña del administrador
     * @return contrasena
     */
    public String getContrasena() {
        return contrasena;
    }

    /**
     * Metodo que permite modificar el correo de un administrador
     * @param contrasena
     */
    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    /**
     * metodo para obtener la lista de entrenadores
     * @return lista entrenadores
     */
    public List<Entrenador> getListaEntrenadores() {
        return listEntrenadores;
    }

    /**
     * Metodo que permite modificar la lista de entrenadores
     * @param listaEntrenadores
     */
    public void setListaEntrenadores(List<Entrenador> listaEntrenadores) {
        this.listEntrenadores = listaEntrenadores;
    }

    /**
     * Metodo que permite modificar la lista de entrenadores
     * @param listEntrenadores
     */
    public void setListEntrenadores(List<Entrenador> listEntrenadores) {
        this.listEntrenadores = listEntrenadores;
    }

    /**
     *  metodo para obtener la lista de clases
     * @return listClases
     */
    public List<Clases> getListClases() {
        return listClases;
    }

    /**
     * Metodo que permite modificar la lista de clases
     * @param listClases
     */
    public void setListClases(List<Clases> listClases) {
        this.listClases = listClases;
    }

    /**
     *  metodo para obtener la lista de usuarios
     * @return
     */
    public List<Usuario> getListUsuarios() {
        return listUsuarios;
    }

    /**
     * Metodo que permite modificar la lista de usuarios
     * @param listUsuarios
     */
    public void setListUsuarios(List<Usuario> listUsuarios) {
        this.listUsuarios = listUsuarios;
    }


    //Metodos del administrador

    /**
     * metodo que permite resgistrar un entrenador
     * @param entrenador
     */
    public void registrarEntrenador(Entrenador entrenador){
        listEntrenadores.add(entrenador);
    }

    /**
     * metodo que permite modificar telefono de un entrenador
     * @param telefono del entrenador
     * @param id del entrenador
     * @return telefono nuevo del entrenador
     */
    public String modificarEntrenador(String telefono, String id){
        String telefonoNuevo="";

        for(Entrenador entrenador:listEntrenadores){
            if(entrenador.getId().equals(id)){
                entrenador.setTelefono(telefono);
            }
        }
        return telefonoNuevo;
    }

    /**
     * metodo que permite eliminar un entrernador
     * @param id
     */
    public void eliminarEntrenador(String id) {
        for (int i = 0; i < listEntrenadores.size(); i++) {
            if (listEntrenadores.get(i).getId().equals(id)) {
                listEntrenadores.remove(i);
                return; // salir después de eliminar
            }
        }
    }

    /**
     * metodo que permite asignar un entrenador a una clase
     * @param idEntrenador
     * @param clase
     */
    public boolean asignarEntrenadorAClase(String idEntrenador, Clases clase) {
        for (Entrenador e : listEntrenadores) {
            if (e.getId().equals(idEntrenador)) {
                clase.setEntrenador(e);
                return true;
            }
        }
        return false;
    }

    /**
     * metodo que valida el login de un administrador
     * @param correo del administrador
     * @param contrasena del administrador
     * @return
     */
    public String login (String correo, String contrasena){
        String login="";

        if(correo.equals("admin@gmail.com")&&contrasena.equals("1234")){
            login=("correo y usuario correcto, bienvenido admin");
        }else{
            login=("no es correcto, no es un admin");
        }
        return login;
    }




    /**
     * metodo para ordenar las clases
     * @return clases ordenadas
     */
    public List<Clases> clasesMasPopulares() {
        List<Clases> ordenadas = new ArrayList<>(listClases);
        ordenadas.sort((a, b) -> Integer.compare(b.getListUsuario().size(), a.getListUsuario().size()));
        return ordenadas;
    }
    public String calcularAsistencia() {
        String resultado = String.valueOf(listUsuarios);
        System.out.println(resultado);
        return resultado;
    }
}
