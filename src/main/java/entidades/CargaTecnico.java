package entidades;

import java.io.Serializable;

public class CargaTecnico implements Serializable {

    private static final long serialVersionUID = 1L;

    private int idTecnico;
    private String nombreTecnico;
    private int recibido;
    private int enDiagnostico;
    private int enReparacion;
    private int listoEntrega;
    private int entregado;

    public CargaTecnico() {
    }

    public int getIdTecnico() {
        return idTecnico;
    }

    public void setIdTecnico(int idTecnico) {
        this.idTecnico = idTecnico;
    }

    public String getNombreTecnico() {
        return nombreTecnico;
    }

    public void setNombreTecnico(String nombreTecnico) {
        this.nombreTecnico = nombreTecnico;
    }

    public int getRecibido() {
        return recibido;
    }

    public void setRecibido(int recibido) {
        this.recibido = recibido;
    }

    public int getEnDiagnostico() {
        return enDiagnostico;
    }

    public void setEnDiagnostico(int enDiagnostico) {
        this.enDiagnostico = enDiagnostico;
    }

    public int getEnReparacion() {
        return enReparacion;
    }

    public void setEnReparacion(int enReparacion) {
        this.enReparacion = enReparacion;
    }

    public int getListoEntrega() {
        return listoEntrega;
    }

    public void setListoEntrega(int listoEntrega) {
        this.listoEntrega = listoEntrega;
    }

    public int getEntregado() {
        return entregado;
    }

    public void setEntregado(int entregado) {
        this.entregado = entregado;
    }

    public int getTotal() {
        return recibido + enDiagnostico + enReparacion + listoEntrega + entregado;
    }
}
