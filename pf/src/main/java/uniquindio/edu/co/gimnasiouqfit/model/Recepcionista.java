package uniquindio.edu.co.gimnasiouqfit.model;


import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;



public class Recepcionista extends Empleado implements  ICalcularAsistencia {

        private List<Usuario> listUsuarios = new ArrayList<>();
        private List<Clases> listClases = new ArrayList<>();


    /**
     * metodo constructor de la clase  recepcionista
     * @param nombre del recepcionista
     * @param id del recepcionista
     * @param telefono del recepcionista
     * @param sueldo del recepcionista
     * @param listUsuarios
     * @param listClases
     */
    public Recepcionista(String nombre, String id, String telefono, double sueldo, List<Usuario> listUsuarios, List<Clases> listClases) {
        super(nombre, id, telefono, sueldo);
        listUsuarios = new ArrayList<>();
        listClases = new  ArrayList<>();
    }

    /**
     * metodo para obtener la lista de ususarios
     * @return lista de usuarios
     */
    public List<Usuario> getListUsuarios() {
        return listUsuarios;
    }

    /**
     * metodo que permite modificar la lista de usuarios
     * @param listUsuarios
     */
    public void setListUsuarios(List<Usuario> listUsuarios) {
        this.listUsuarios = listUsuarios;
    }

    /**
     * metodo para obtener la lista  de clases
     * @return lista de clases
     */
    public List<Clases> getListClases() {
        return listClases;
    }

    /**
     * metodo que permite modificar lista de clases
     * @param listClases
     */
    public void setListClases(List<Clases> listClases) {
        this.listClases = listClases;
    }

    /**
     * metodo que permite agregar un nuevo usuario
     * @param usuario
     */
   public void agregarUsuario(Usuario usuario){
        if(13< usuario.getEdad()){
            listUsuarios.add(usuario);
        } else {
            System.out.println("Usuario tiene que ser mayor  a 13 años");
        }
   }

    /**
     * metodo que permite verificar usuario existente
     * @param usuario
     * @return si el usuario existe o no
     */
    public boolean verificarUsuario(Usuario usuario) {
        boolean bandera = false;
        for(Usuario usu : listUsuarios){
            if(usuario.getId() == usuario.getId()){
                bandera = true;
            }
        }
        return bandera;
    }

    public boolean asignarMembresia(){
return false;
    }

    /**
     * metodo que permite reservar clase
     * @param usuario
     * @param clase
     * @return si el usuario es agregado a una clase o no
     */
    public boolean reservarClase(Usuario usuario, Clases clase) {
        if (usuario == null || clase == null) {
            return false;
        }else if (clase.getListUsuario().contains(usuario)) {
            return false;
        } else if (clase.getListUsuario().size() >= clase.getCupoMaximo()) {
            return false;
        }else{
            clase.getListUsuario().add(usuario);
        }
        return true;
    }


    /**
     * metodo que permite ver usuarios activos
     * @return usuarios activos
     */
    public List<Usuario> obtenerUsuariosActivos() {
        List<Usuario> activos = new ArrayList<>();
        for (Usuario u : listUsuarios) {
            if (u.getMembresia() != null && u.getMembresia().estaActiva()) {
                activos.add(u);
            }
        }
        return activos;
    }

    /**
     * metodo que permite ordenar las clases
     * @return clases ordenadas
     */
    public List<Clases> clasesMasReservadas() {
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
