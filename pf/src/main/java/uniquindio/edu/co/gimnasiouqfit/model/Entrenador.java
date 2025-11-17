package uniquindio.edu.co.gimnasiouqfit.model;

public class Entrenador extends Empleado{

    private String especialidad;

    /**
     * metodo constructor de la clase entrenador
     * @param nombre del entrenador
     * @param id del entrenador
     * @param telefono del entrenador
     * @param sueldo del entrenador
     * @param especialidad del entrenador
     */
    public Entrenador(String nombre, String id, String telefono, double sueldo, String especialidad) {
        super(nombre, id,telefono, sueldo);
        this.especialidad=especialidad;
    }

    /**
     * metodo para obtener especialidad
     * @return
     */
    public String getEspecialidad() {
        return especialidad;
    }

    /**
     * Metodo que permite modificar la especialidad
     * @param especialidad
     */
    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }


    public void consultarClasesAsignadas(){


    }


    @Override
    public String toString() {
        return "Entrenador{" +
                "especialidad='" + especialidad + '\'' +
                '}';
    }
}



