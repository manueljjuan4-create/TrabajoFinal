package uniquindio.edu.co.gimnasiouqfit.model;

public class Reserva {

    private String id;

    //relaciones
    private Usuario usuario;
    private Clases clases;

    public Reserva(String id, Clases clases, Usuario usuario) {
        this.id = id;
        this.clases = clases;
        this.usuario = usuario;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Clases getClases() {
        return clases;
    }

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



