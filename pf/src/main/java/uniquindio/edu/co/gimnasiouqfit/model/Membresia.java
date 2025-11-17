package uniquindio.edu.co.gimnasiouqfit.model;

import java.time.LocalDate;

import static uniquindio.edu.co.gimnasiouqfit.model.TipoMembresia.*;

public class Membresia {

    private TipoMembresia tipoMembresia;
    private TipoCostoMembresia tipoCostoMembresia;
    private String fechaInicio, fechaFin;

    /**
     * metodo constructor de la clase membresia
     * @param tipoMembresia
     * @param tipoCostoMembresia
     * @param fechaInicio
     * @param fechaFin
     */
    public Membresia(TipoMembresia tipoMembresia, TipoCostoMembresia tipoCostoMembresia, String fechaInicio, String fechaFin) {
        this.tipoMembresia = tipoMembresia;
        this.tipoCostoMembresia = tipoCostoMembresia;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
    }

    /**
     * metodo para obtener el tipp de memebresia
     * @return tipo membresia
     */
    public TipoMembresia getTipoMembresia() {
        return tipoMembresia;
    }

    /**
     * Metodo que permite modificar tipo de membresia
     * @param tipoMembresia
     */
    public void setTipoMembresia(TipoMembresia tipoMembresia) {
        this.tipoMembresia = tipoMembresia;
    }

    /**
     * metodo para obtener el costo de la membresia
     * @return tipo costo membresia
     */
    public TipoCostoMembresia getTipoCostoMembresia() {
        return tipoCostoMembresia;
    }

    /**
     * Metodo que permite modificar tipo costo membresia
     * @param tipoCostoMembresia
     */
    public void setTipoCostoMembresia(TipoCostoMembresia tipoCostoMembresia) {
        this.tipoCostoMembresia = tipoCostoMembresia;
    }

    /**
     * metodo para obtener la fecha de inicio
     * @return fevha inicio
     */
    public String getFechaInicio() {
        return fechaInicio;
    }

    /**
     * Metodo que permite modificar fecha de inicio
     * @param fechaInicio
     */
    public void setFechaInicio(String fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    /**
     * metodo para obtener la fecha de fin
     * @return fecha fin
     */
    public String getFechaFin() {
        return fechaFin;
    }

    /**
     * Metodo que permite modificar fecha de fin
     * @param fechaFin
     */
    public void setFechaFin(String fechaFin) {
        this.fechaFin = fechaFin;
    }

    @Override
    public String toString() {
        return "Membresia{" +
                "tipoMembresia=" + tipoMembresia +
                ", tipoCostoMembresia=" + tipoCostoMembresia +
                ", fechaInicio='" + fechaInicio + '\'' +
                ", fechaFin='" + fechaFin + '\'' +
                '}';
    }

    public boolean estaActiva() {
        return false;
    }


}
