package uniquindio.edu.co.gimnasiouqfit.model;

import java.time.LocalDate;

import static uniquindio.edu.co.gimnasiouqfit.model.TipoMembresia.*;

public class Membresia {

    private TipoMembresia tipoMembresia;
    private TipoCostoMembresia tipoCostoMembresia;
    private String fechaInicio, fechaFin;

    public Membresia(TipoMembresia tipoMembresia, TipoCostoMembresia tipoCostoMembresia, String fechaInicio, String fechaFin) {
        this.tipoMembresia = tipoMembresia;
        this.tipoCostoMembresia = tipoCostoMembresia;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
    }

    public TipoMembresia getTipoMembresia() {
        return tipoMembresia;
    }

    public void setTipoMembresia(TipoMembresia tipoMembresia) {
        this.tipoMembresia = tipoMembresia;
    }

    public TipoCostoMembresia getTipoCostoMembresia() {
        return tipoCostoMembresia;
    }

    public void setTipoCostoMembresia(TipoCostoMembresia tipoCostoMembresia) {
        this.tipoCostoMembresia = tipoCostoMembresia;
    }

    public String getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(String fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public String getFechaFin() {
        return fechaFin;
    }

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
