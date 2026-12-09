package interfaces;

import java.util.List;

import entidades.EstadoAtencion;

public interface EstadoAtencionDAO {

    List<EstadoAtencion> listar();

    EstadoAtencion buscar(int id);
}
