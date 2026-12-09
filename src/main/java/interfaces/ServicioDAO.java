package interfaces;

import java.sql.Date;
import java.util.List;

import entidades.CargaTecnico;
import entidades.Diagnostico;
import entidades.ResumenEstado;
import entidades.Servicio;

public interface ServicioDAO {

    List<Servicio> listar();

    Servicio buscar(int id);

    List<Servicio> listarPorFiltros(Integer idEstado, Integer idTecnico, Integer idCliente,
                                    Date desde, Date hasta);

    List<Servicio> historialPorEquipo(int idEquipo);

    int registrarServicioTransaccional(Servicio servicio, Diagnostico diagnostico) throws Exception;

    int actualizarEstado(int idServicio, int idEstado);

    boolean tieneServicioAbierto(int idEquipo);

    List<ResumenEstado> resumenPorEstado(Date desde, Date hasta, Integer idEstado);

    List<Servicio> detalleReporte(Date desde, Date hasta, Integer idEstado);

    List<CargaTecnico> cargaPorTecnico(Date desde, Date hasta, Integer idTecnico);
}
