package uniquindio.edu.co.gimnasiouqfit.model;

public class Entrenador extends Empleado{

    private String especialidad;

    public Entrenador(String nombre, String id, String telefono, double sueldo, String especialidad) {
        super(nombre, id,telefono, sueldo);
        assert sueldo > 0;
        this.especialidad=especialidad;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }


    public void consultarClasesAsignadas(){


    }

}



