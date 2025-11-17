package uniquindio.edu.co.gimnasiouqfit.model;

public class Empleado extends Persona{

    private double sueldo;

    public Empleado(String nombre, String id, String telefono, double sueldo){
        super(nombre, id, telefono);
        this.sueldo=sueldo;
    }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }
}
