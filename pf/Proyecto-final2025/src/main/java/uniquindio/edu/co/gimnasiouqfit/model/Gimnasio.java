package uniquindio.edu.co.gimnasiouqfit.model;

import java.util.ArrayList;
import java.util.List;

public class Gimnasio {

    private String nombre;
    private String id;
    private String direccion;
    private List<Usuario> listUsuarios = new ArrayList<>();
    private List<Empleado> listEmpleados = new ArrayList<>();
    private List<Clases> listClases = new ArrayList<>();
    private List<Membresia> listMembresia = new ArrayList<>();


    /**
     *
     * @param nombre
     * @param id
     * @param direccion
     * @param listUsuarios
     * @param listEmpleados
     * @param listClases
     */
    public Gimnasio(String nombre, String id, String direccion, List<Usuario> listUsuarios,List<Empleado> listEmpleados, List<Clases> listClases) {
        this.nombre = nombre;
        this.id = id;
        this.direccion = direccion;
        this.listUsuarios= new ArrayList<>();
        this.listEmpleados = new ArrayList<>();
        this.listClases = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<Usuario> getListUsuarios() {
        return listUsuarios;
    }

    public void setListUsuarios(List<Usuario> listUsuarios) {
        this.listUsuarios = listUsuarios;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public List<Empleado> getListEmpleados() {
        return listEmpleados;
    }

    public void setListEmpleados(List<Empleado> listEmpleados) {
        this.listEmpleados = listEmpleados;
    }


    public void agregarUsuario (Usuario usuario){
        listUsuarios.add(usuario);
    }

    public void agregarEmpleado (Empleado empleado){
        listEmpleados.add(empleado);
    }


    public boolean verificarEmpleado(Empleado empleado) {
        boolean bandera = false;
        for(Empleado emp : listEmpleados){
            if(empleado.getId() == empleado.getId()){
                bandera = true;
            }
        }
        return bandera;
    }



}

