package entidades;

import java.io.Serializable;

public class EstadoAtencion implements Serializable {

    private static final long serialVersionUID = 1L;

    private int idEstado;
    private String nombre;

    public EstadoAtencion() {
    }

    public EstadoAtencion(int idEstado, String nombre) {
        this.idEstado = idEstado;
        this.nombre = nombre;
    }

    public int getIdEstado() {
        return idEstado;
    }

    public void setIdEstado(int idEstado) {
        this.idEstado = idEstado;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
