package uniquindio.edu.co.gimnasiouqfit.model;

public class Estudiante extends Usuario{
    /**
     * metodo constructor de la clase estudiante
     * @param nombre del estudiante
     * @param id del estudiante
     * @param telefono del estudiante
     * @param edad del estudiante
     * @param membresia del estudiante
     */
    public Estudiante(String nombre, String id, String telefono, int edad, Membresia membresia) {
        super(nombre, id, telefono, edad, membresia);
    }



}
