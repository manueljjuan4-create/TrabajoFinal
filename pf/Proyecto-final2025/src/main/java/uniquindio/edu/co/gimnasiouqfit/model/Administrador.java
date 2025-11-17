package uniquindio.edu.co.gimnasiouqfit.model;

import java.util.ArrayList;
import java.util.List;

public class Administrador extends Empleado {

    private String correo, contrasena;

    private List<Entrenador> listEntrenadores = new ArrayList<>();
    private List<Clases> listClases = new ArrayList<>();
    private List<Usuario> listUsuarios = new ArrayList<>();

    public Administrador(String nombre, String id, String telefono, double sueldo, String correo, String contrasena, List<Entrenador> listEntrenadores,  List<Clases> listClases, List<Usuario> listUsuarios) {
        super(nombre, id, telefono, sueldo);
        this.correo = correo;
        this.contrasena = contrasena;
        listEntrenadores = new ArrayList<>();
        listClases = new ArrayList<>();
        listUsuarios = new ArrayList<>();
    }


    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public List<Entrenador> getListaEntrenadores() {
        return listEntrenadores;
    }

    public void setListaEntrenadores(List<Entrenador> listaEntrenadores) {
        this.listEntrenadores = listaEntrenadores;
    }


    public List<Entrenador> getListEntrenadores() {
        return listEntrenadores;
    }

    public void setListEntrenadores(List<Entrenador> listEntrenadores) {
        this.listEntrenadores = listEntrenadores;
    }

    public List<Clases> getListClases() {
        return listClases;
    }

    public void setListClases(List<Clases> listClases) {
        this.listClases = listClases;
    }

    public List<Usuario> getListUsuarios() {
        return listUsuarios;
    }

    public void setListUsuarios(List<Usuario> listUsuarios) {
        this.listUsuarios = listUsuarios;
    }


    //Metodos del administrador

    public void registrarEntrenador(Entrenador entrenador){
        listEntrenadores.add(entrenador);
    }

    public String modificarEntrenador(String telefono, String id){
        String telefonoNuevo="";

        for(Entrenador entrenador:listEntrenadores){
            if(entrenador.getId().equals(id)){
                entrenador.setTelefono(telefono);
            }
        }
        return telefonoNuevo;
    }

    public void eliminarEntrenador(String id){
        for(Entrenador entrenador:listEntrenadores){
            if(entrenador.getId().equals(id)){
                listEntrenadores.remove(entrenador);
            }
        }
    }

    public boolean asignarEntrenadorAClase(String idEntrenador, Clases clase) {
        for (Entrenador e : listEntrenadores) {
            if (e.getId().equals(idEntrenador)) {
                clase.setEntrenador(e);
                return true;
            }
        }
        return false;
    }


    public String login (String correo, String contrasena){
        String login="";

        if(correo.equals("admin@gmail.com")&&contrasena.equals("1234")){
            login=("correo y usuario correcto, bienvenido admin");
        }else{
            login=("no es correcto, no es un admin");
        }
        return login;
    }

    public int obtenerTotalAsistencias() {
        int total = 0;
        for (Clases c : listClases) {
            total += c.getListUsuario().size();
        }
        return total;
    }



    public List<Clases> clasesMasPopulares() {
        List<Clases> ordenadas = new ArrayList<>(listClases);
        ordenadas.sort((a, b) -> Integer.compare(b.getListUsuario().size(), a.getListUsuario().size()));
        return ordenadas;
    }

}
