package entidades;

import java.io.Serializable;

public class ResumenEstado implements Serializable {

    private static final long serialVersionUID = 1L;

    private String nombreEstado;
    private int cantidad;

    public ResumenEstado() {
    }

    public ResumenEstado(String nombreEstado, int cantidad) {
        this.nombreEstado = nombreEstado;
        this.cantidad = cantidad;
    }

    public String getNombreEstado() {
        return nombreEstado;
    }

    public void setNombreEstado(String nombreEstado) {
        this.nombreEstado = nombreEstado;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
}
