package uniquindio.edu.co.gimnasiouqfit.model;

public class Reserva {

    private String id;

    //relaciones
    private Usuario usuario;
    private Clases clases;

    /**
     * metodo constructor de la clase reserva
     * @param id dela resrva
     * @param clases
     * @param usuario
     */
    public Reserva(String id, Clases clases, Usuario usuario) {
        this.id = id;
        this.clases = clases;
        this.usuario = usuario;
    }

    /**
     * metodo para obtener el usuario
     * @return usuario
     */
    public Usuario getUsuario() {
        return usuario;
    }

    /**
     * metodo que permite modificar el usuario
     * @param usuario
     */
    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    /**
     * metodo para obtener el id
     * @return id
     */
    public String getId() {
        return id;
    }

    /**
     *  metodo que permite modificar el id
     * @param id
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * metodo para obtener las clases
     * @return clases
     */
    public Clases getClases() {
        return clases;
    }

    /**
     * metodo que permite modificar la clase
     * @param clases
     */
    public void setClases(Clases clases) {
        this.clases = clases;
    }


    @Override
    public String toString() {
        return "Reserva{" +
                "id='" + id + '\'' +
                ", usuario=" + usuario +
                ", clases=" + clases +
                '}';
    }
}



