package entidades;

import java.io.Serializable;
import java.sql.Timestamp;

public class Diagnostico implements Serializable {

    private static final long serialVersionUID = 1L;

    private int idDiagnostico;
    private int idServicio;
    private String descripcion;
    private String accionRealizada;
    private Timestamp fecha;

    public Diagnostico() {
    }

    public Diagnostico(int idDiagnostico, int idServicio, String descripcion,
                       String accionRealizada, Timestamp fecha) {
        this.idDiagnostico = idDiagnostico;
        this.idServicio = idServicio;
        this.descripcion = descripcion;
        this.accionRealizada = accionRealizada;
        this.fecha = fecha;
    }

    public int getIdDiagnostico() {
        return idDiagnostico;
    }

    public void setIdDiagnostico(int idDiagnostico) {
        this.idDiagnostico = idDiagnostico;
    }

    public int getIdServicio() {
        return idServicio;
    }

    public void setIdServicio(int idServicio) {
        this.idServicio = idServicio;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getAccionRealizada() {
        return accionRealizada;
    }

    public void setAccionRealizada(String accionRealizada) {
        this.accionRealizada = accionRealizada;
    }

    public Timestamp getFecha() {
        return fecha;
    }

    public void setFecha(Timestamp fecha) {
        this.fecha = fecha;
    }
}
