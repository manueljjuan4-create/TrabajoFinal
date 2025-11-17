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
     * metodo constructor de la clase gimnasio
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

    /**
     * metodo para obtener nombre del gimnasio
     * @return nombre
     */
    public String getNombre() {
        return nombre;
    }

    /**
     *  Metodo que permite modificar nombre
     * @param nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * metodo para obtener id
     * @return id
     */
    public String getId() {
        return id;
    }

    /**
     * Metodo que permite modificar nombre
     * @param id
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * metodo para obtener lista de usuarios
     * @return listusuarios
     */
    public List<Usuario> getListUsuarios() {
        return listUsuarios;
    }

    /**
     * Metodo que permite modificar lista de usuarios
     * @param listUsuarios
     */
    public void setListUsuarios(List<Usuario> listUsuarios) {
        this.listUsuarios = listUsuarios;
    }

    /**
     * metodo para obtener direccion del gimnasio
     * @return direccion
     */
    public String getDireccion() {
        return direccion;
    }

    /**
     * Metodo que permite modificar la direccion del gimnasio
     * @param direccion
     */
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    /**
     * metodo para obtener la lista de empleados del gimnasio
     * @return lista de empleados
     */
    public List<Empleado> getListEmpleados() {
        return listEmpleados;
    }

    /**
     * Metodo que permite modificar la lista de empleados
     * @param listEmpleados
     */
    public void setListEmpleados(List<Empleado> listEmpleados) {
        this.listEmpleados = listEmpleados;
    }

    /**
     * metodo que permite agregar usuarios a el gimnasio
     * @param usuario
     */
    public void agregarUsuario (Usuario usuario){
        listUsuarios.add(usuario);
    }

    /**
     * metodo que permite agregar empleados  a el gimnasio
     * @param empleado
     */
    public void agregarEmpleado (Empleado empleado){
        listEmpleados.add(empleado);
    }

    /**
     * metodo que permite verificar si existe el empelado
     * @param empleado
     * @return si empelado existe mediante el id
     */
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

