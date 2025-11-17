package uniquindio.edu.co.gimnasiouqfit.model;

public class Usuario extends Persona{

    private int edad;
    private Membresia membresia;

    /**
     * metodo constructor de la clase usuario
     * @param nombre del usuario
     * @param id del usuario
     * @param telefono del usuario
     * @param edad del usuario
     * @param membresia del usuario
     */
    public Usuario(String nombre, String id, String telefono, int edad, Membresia membresia) {
        super(nombre, id, telefono);
        this.edad = edad;
        this.membresia = membresia;
    }

    /**
     * metodo que permite obtener la edad
     * @return edad
     */
    public int getEdad() {
        return edad;
    }

    /**
     * metodo que permite modificar la edad
     * @param edad
     */
    public void setEdad(int edad) {
        this.edad = edad;
    }

    /**
     *  metodo que permite obtener membresia
     * @return membresia
     */
    public Membresia getMembresia() {
        return membresia;
    }

    /**
     * metodo que permite modificar la membresia
     * @param membresia
     */
    public void setMembresia(Membresia membresia) {
        this.membresia = membresia;
    }


    @Override
    public String toString() {
        return "Usuario{" +
                "edad=" + edad +
                ", membresia=" + membresia +
                '}';
    }
}
