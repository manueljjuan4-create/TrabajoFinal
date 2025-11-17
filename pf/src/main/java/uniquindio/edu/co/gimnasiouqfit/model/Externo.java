package uniquindio.edu.co.gimnasiouqfit.model;

public class Externo extends Usuario{
    /**
     * metodo constructor de la clase externo
     * @param nombre del externo
     * @param id del externo
     * @param telefono del externo
     * @param edad del externo
     * @param membresia del externo
     */
    public Externo(String nombre, String id, String telefono, int edad, Membresia membresia){
        super(nombre, id, telefono, edad, membresia);
    }
}
