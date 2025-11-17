package uniquindio.edu.co.gimnasiouqfit.model;

public class Usuario extends Persona{

    private int edad;
    private Membresia membresia;

    public Usuario(String nombre, String id, String telefono, int edad, Membresia membresia) {

        super(nombre, id, telefono);
        assert edad>0;
        this.edad = edad;
        this.membresia = membresia;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public Membresia getMembresia() {
        return membresia;
    }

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
