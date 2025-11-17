package uniquindio.edu.co.gimnasiouqfit.model;

public class Empleado extends Persona{

    private double sueldo;

    /**
     * metodo constrctor de la clase empleado
     * @param nombre del empleado
     * @param id del empleado
     * @param telefono del empleado
     * @param sueldo del empleado
     */
    public Empleado(String nombre, String id, String telefono, double sueldo){
        super(nombre, id, telefono);
        this.sueldo=sueldo;
    }

    /**
     *  metodo para obtener sueldo
     * @return sueldo
     */
    public double getSueldo() {
        return sueldo;
    }

    /**
     * Metodo que permite modificar sueldo
     * @param sueldo
     */
    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }
}
