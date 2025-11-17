package uniquindio.edu.co.gimnasiouqfit.model;

public class Trabajador extends Usuario{
    /**
     * metodo consteuctor de la clase trabajador
     * @param nombre del trabajador
     * @param id  del trabajador
     * @param telefono  del trabajador
     * @param edad  del trabajador
     * @param membresia
     */
    public Trabajador(String nombre, String id, String telefono, int edad, Membresia membresia){
        super(nombre, id, telefono, edad, membresia);
    }
}
