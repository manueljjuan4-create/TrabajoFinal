package uniquindio.edu.co.gimnasiouqfit.model;


import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;



public class Recepcionista extends Empleado{

        private List<Usuario> listUsuarios = new ArrayList<>();
        private List<Clases> listClases = new ArrayList<>();



    public Recepcionista(String nombre, String id, String telefono, double sueldo, List<Usuario> listUsuarios, List<Clases> listClases) {
        super(nombre, id, telefono, sueldo);
        listUsuarios = new ArrayList<>();
        listClases = new  ArrayList<>();
    }

    public List<Usuario> getListUsuarios() {
        return listUsuarios;
    }

    public void setListUsuarios(List<Usuario> listUsuarios) {
        this.listUsuarios = listUsuarios;
    }


    public List<Clases> getListClases() {
        return listClases;
    }

    public void setListClases(List<Clases> listClases) {
        this.listClases = listClases;
    }

   public void agregarUsuario(Usuario usuario){
        if(13< usuario.getEdad()){
            listUsuarios.add(usuario);
        } else {
            System.out.println("Usuario tiene que ser mayor  a 13 años");
        }
   }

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





    public List<Usuario> obtenerUsuariosActivos() {
        List<Usuario> activos = new ArrayList<>();
        for (Usuario usu : listUsuarios) {
            if (usu.getMembresia() != null && usu.getMembresia().estaActiva()) {
                activos.add(usu);
            }
        }
        return activos;
    }

    public List<Clases> clasesMasReservadas() {
        List<Clases> ordenadas = new ArrayList<>(listClases);
        ordenadas.sort((a, b) -> Integer.compare(b.getListUsuario().size(), a.getListUsuario().size()));
        return ordenadas;
    }




}
