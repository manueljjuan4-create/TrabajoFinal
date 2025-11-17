package uniquindio.edu.co.gimnasiouqfit.model;

public class Persona {


    private  String nombre;
    private String id;
    private String telefono;

    /**
     *metodo constructor de la clase persona
     * @param nombre de la persona
     * @param id de la persona
     * @param telefono de la persona
     */

    public Persona(String nombre, String id, String telefono) {
        this.nombre = nombre;
        this.id = id;
        this.telefono = telefono;
    }

    /**
     *  metodo para obtener el nombre de la persona
     * @return nombre
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Metodo que permite modificar el nombre de la persona
     * @param nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * metodo para obtener el id de la persona
     * @return id
     */
    public String getId() {
        return id;
    }

    /**
     * Metodo que permite modificar el id  de la persona
     * @param id
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * metodo para obtener el telefono  de la persona
     * @return telefono
     */
    public String getTelefono() {
        return telefono;
    }

    /**
     * Metodo que permite modificar el nombre   de la persona
     * @param telefono
     */
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return "Persona{" +
                "nombre='" + nombre + '\'' +
                ", id='" + id + '\'' +
                ", telefono='" + telefono + '\'' +
                '}';
    }
}
