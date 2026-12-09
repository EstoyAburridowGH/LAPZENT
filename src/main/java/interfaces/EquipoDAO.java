package interfaces;

import java.util.List;

import entidades.Equipo;

public interface EquipoDAO {

    List<Equipo> listar();

    List<Equipo> listarPorCliente(int idCliente);

    Equipo buscar(int id);

    int registrar(Equipo obj);

    int actualizar(Equipo obj);

    int eliminar(int id);

    boolean existeSerie(String serie, int idExcluir);

    int contarServicios(int idEquipo);
}
