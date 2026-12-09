package modelo;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import entidades.CargaTecnico;
import entidades.Diagnostico;
import entidades.ResumenEstado;
import entidades.Servicio;
import interfaces.ServicioDAO;
import utils.MySQLConnection;

public class MySQLServicioDAO implements ServicioDAO {

    private static final String SELECT_BASE =
            "SELECT s.idServicio, s.idEquipo, s.idTecnico, s.idEstado, s.fallaReportada, "
            + "s.fechaIngreso, s.fechaEntrega, "
            + "c.nombres AS clienteNombres, c.apellidos AS clienteApellidos, "
            + "c.documento AS clienteDocumento, "
            + "u.nombres AS tecnicoNombres, u.apellidos AS tecnicoApellidos, "
            + "ea.nombre AS estadoNombre, "
            + "eq.tipo AS equipoTipo, eq.marca AS equipoMarca, eq.modelo AS equipoModelo, "
            + "eq.serie AS equipoSerie, "
            + "d.descripcion AS diagDescripcion, d.accionRealizada AS diagAccion, d.fecha AS diagFecha "
            + "FROM Servicio s "
            + "INNER JOIN Equipo eq ON eq.idEquipo = s.idEquipo "
            + "INNER JOIN Cliente c ON c.idCliente = eq.idCliente "
            + "INNER JOIN Usuario u ON u.idUsuario = s.idTecnico "
            + "INNER JOIN EstadoAtencion ea ON ea.idEstado = s.idEstado "
            + "LEFT JOIN Diagnostico d ON d.idServicio = s.idServicio "
            + "AND d.idDiagnostico = (SELECT MAX(d2.idDiagnostico) FROM Diagnostico d2 "
            + "WHERE d2.idServicio = s.idServicio) ";

    @Override
    public List<Servicio> listar() {
        return ejecutarListado(SELECT_BASE + "ORDER BY s.fechaIngreso DESC");
    }

    @Override
    public Servicio buscar(int id) {
        String sql = SELECT_BASE + "WHERE s.idServicio = ?";
        try (Connection cn = MySQLConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapear(rs);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar servicio: " + e.getMessage(), e);
        }
        return null;
    }

    @Override
    public List<Servicio> listarPorFiltros(Integer idEstado, Integer idTecnico, Integer idCliente,
                                           Date desde, Date hasta) {
        StringBuilder sql = new StringBuilder(SELECT_BASE).append("WHERE 1 = 1 ");
        List<Object> params = new ArrayList<>();
        if (idEstado != null) {
            sql.append("AND s.idEstado = ? ");
            params.add(idEstado);
        }
        if (idTecnico != null) {
            sql.append("AND s.idTecnico = ? ");
            params.add(idTecnico);
        }
        if (idCliente != null) {
            sql.append("AND c.idCliente = ? ");
            params.add(idCliente);
        }
        if (desde != null) {
            sql.append("AND DATE(s.fechaIngreso) >= ? ");
            params.add(desde);
        }
        if (hasta != null) {
            sql.append("AND DATE(s.fechaIngreso) <= ? ");
            params.add(hasta);
        }
        sql.append("ORDER BY s.fechaIngreso DESC");
        return ejecutarListado(sql.toString(), params.toArray());
    }

    @Override
    public List<Servicio> historialPorEquipo(int idEquipo) {
        String sql = SELECT_BASE + "WHERE s.idEquipo = ? ORDER BY s.fechaIngreso ASC";
        try (Connection cn = MySQLConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, idEquipo);
            List<Servicio> lista = new ArrayList<>();
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapear(rs));
                }
            }
            return lista;
        } catch (SQLException e) {
            throw new RuntimeException("Error al consultar historial: " + e.getMessage(), e);
        }
    }

    @Override
    public int registrarServicioTransaccional(Servicio servicio, Diagnostico diagnostico)
            throws Exception {
        Connection cn = null;
        try {
            cn = MySQLConnection.getConnection();
            cn.setAutoCommit(false);

            if (tieneServicioAbierto(cn, servicio.getIdEquipo())) {
                throw new SQLException("El equipo ya tiene un servicio abierto.");
            }

            String sqlServicio = "INSERT INTO Servicio "
                    + "(idEquipo, idTecnico, idEstado, fallaReportada) VALUES (?, ?, ?, ?)";
            int idServicio;
            try (PreparedStatement ps = cn.prepareStatement(sqlServicio, Statement.RETURN_GENERATED_KEYS)) {
                ps.setInt(1, servicio.getIdEquipo());
                ps.setInt(2, servicio.getIdTecnico());
                ps.setInt(3, servicio.getIdEstado());
                ps.setString(4, servicio.getFallaReportada());
                ps.executeUpdate();
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (!rs.next()) {
                        throw new SQLException("No se pudo obtener el id del servicio.");
                    }
                    idServicio = rs.getInt(1);
                }
            }

            String sqlDiagnostico = "INSERT INTO Diagnostico "
                    + "(idServicio, descripcion, accionRealizada) VALUES (?, ?, ?)";
            try (PreparedStatement ps = cn.prepareStatement(sqlDiagnostico)) {
                ps.setInt(1, idServicio);
                ps.setString(2, diagnostico.getDescripcion());
                ps.setString(3, diagnostico.getAccionRealizada());
                ps.executeUpdate();
            }

            cn.commit();
            servicio.setIdServicio(idServicio);
            return idServicio;
        } catch (Exception e) {
            if (cn != null) {
                try {
                    cn.rollback();
                } catch (SQLException ignored) {

                }
            }
            throw e;
        } finally {
            if (cn != null) {
                try {
                    cn.setAutoCommit(true);
                } catch (SQLException ignored) {

                }
                try {
                    cn.close();
                } catch (SQLException ignored) {

                }
            }
        }
    }

    @Override
    public int actualizarEstado(int idServicio, int idEstado) {
        String sql = "UPDATE Servicio SET idEstado = ?, "
                + "fechaEntrega = IF((SELECT nombre FROM EstadoAtencion WHERE idEstado = ?) = 'Entregado', "
                + "NOW(), fechaEntrega) WHERE idServicio = ?";
        try (Connection cn = MySQLConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, idEstado);
            ps.setInt(2, idEstado);
            ps.setInt(3, idServicio);
            return ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar estado: " + e.getMessage(), e);
        }
    }

    @Override
    public boolean tieneServicioAbierto(int idEquipo) {
        try (Connection cn = MySQLConnection.getConnection()) {
            return tieneServicioAbierto(cn, idEquipo);
        } catch (SQLException e) {
            throw new RuntimeException("Error al validar servicio abierto: " + e.getMessage(), e);
        }
    }

    private boolean tieneServicioAbierto(Connection cn, int idEquipo) throws SQLException {
        String sql = "SELECT COUNT(*) FROM Servicio s "
                + "INNER JOIN EstadoAtencion e ON e.idEstado = s.idEstado "
                + "WHERE s.idEquipo = ? AND e.nombre <> 'Entregado'";
        try (PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, idEquipo);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        }
    }

    @Override
    public List<ResumenEstado> resumenPorEstado(Date desde, Date hasta, Integer idEstado) {
        List<ResumenEstado> lista = new ArrayList<>();
        StringBuilder sql = new StringBuilder(
                "SELECT ea.nombre, COUNT(*) AS cantidad "
                + "FROM Servicio s INNER JOIN EstadoAtencion ea ON ea.idEstado = s.idEstado "
                + "WHERE DATE(s.fechaIngreso) BETWEEN ? AND ? ");
        if (idEstado != null) {
            sql.append("AND s.idEstado = ? ");
        }
        sql.append("GROUP BY ea.idEstado, ea.nombre ORDER BY ea.idEstado");
        try (Connection cn = MySQLConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql.toString())) {
            ps.setDate(1, desde);
            ps.setDate(2, hasta);
            if (idEstado != null) {
                ps.setInt(3, idEstado);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(new ResumenEstado(rs.getString("nombre"), rs.getInt("cantidad")));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al generar el resumen por estado: " + e.getMessage(), e);
        }
        return lista;
    }

    @Override
    public List<Servicio> detalleReporte(Date desde, Date hasta, Integer idEstado) {
        StringBuilder sql = new StringBuilder(SELECT_BASE)
                .append("WHERE DATE(s.fechaIngreso) BETWEEN ? AND ? ");
        List<Object> params = new ArrayList<>();
        params.add(desde);
        params.add(hasta);
        if (idEstado != null) {
            sql.append("AND s.idEstado = ? ");
            params.add(idEstado);
        }
        sql.append("ORDER BY s.fechaIngreso DESC");
        return ejecutarListado(sql.toString(), params.toArray());
    }

    @Override
    public List<CargaTecnico> cargaPorTecnico(Date desde, Date hasta, Integer idTecnico) {
        List<CargaTecnico> lista = new ArrayList<>();
        StringBuilder sql = new StringBuilder(
                "SELECT u.idUsuario, CONCAT(u.nombres, ' ', u.apellidos) AS tecnico, "
                + "SUM(CASE WHEN ea.nombre = 'Recibido' THEN 1 ELSE 0 END) AS recibido, "
                + "SUM(CASE WHEN ea.nombre = 'En diagnostico' THEN 1 ELSE 0 END) AS enDiagnostico, "
                + "SUM(CASE WHEN ea.nombre = 'En reparacion' THEN 1 ELSE 0 END) AS enReparacion, "
                + "SUM(CASE WHEN ea.nombre = 'Listo para entrega' THEN 1 ELSE 0 END) AS listoEntrega, "
                + "SUM(CASE WHEN ea.nombre = 'Entregado' THEN 1 ELSE 0 END) AS entregado "
                + "FROM Usuario u "
                + "INNER JOIN Rol r ON r.idRol = u.idRol AND r.nombre = 'Tecnico' "
                + "LEFT JOIN Servicio s ON s.idTecnico = u.idUsuario "
                + "AND DATE(s.fechaIngreso) BETWEEN ? AND ? "
                + "LEFT JOIN EstadoAtencion ea ON ea.idEstado = s.idEstado "
                + "WHERE u.estado = 'A' ");
        if (idTecnico != null) {
            sql.append("AND u.idUsuario = ? ");
        }
        sql.append("GROUP BY u.idUsuario, u.nombres, u.apellidos ORDER BY u.apellidos, u.nombres");
        try (Connection cn = MySQLConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql.toString())) {
            ps.setDate(1, desde);
            ps.setDate(2, hasta);
            if (idTecnico != null) {
                ps.setInt(3, idTecnico);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    CargaTecnico c = new CargaTecnico();
                    c.setIdTecnico(rs.getInt("idUsuario"));
                    c.setNombreTecnico(rs.getString("tecnico"));
                    c.setRecibido(rs.getInt("recibido"));
                    c.setEnDiagnostico(rs.getInt("enDiagnostico"));
                    c.setEnReparacion(rs.getInt("enReparacion"));
                    c.setListoEntrega(rs.getInt("listoEntrega"));
                    c.setEntregado(rs.getInt("entregado"));
                    lista.add(c);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al generar la carga por tecnico: " + e.getMessage(), e);
        }
        return lista;
    }

    private List<Servicio> ejecutarListado(String sql, Object... params) {
        List<Servicio> lista = new ArrayList<>();
        try (Connection cn = MySQLConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            for (int i = 0; i < params.length; i++) {
                ps.setObject(i + 1, params[i]);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapear(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al listar servicios: " + e.getMessage(), e);
        }
        return lista;
    }

    private Servicio mapear(ResultSet rs) throws SQLException {
        Servicio s = new Servicio();
        s.setIdServicio(rs.getInt("idServicio"));
        s.setIdEquipo(rs.getInt("idEquipo"));
        s.setIdTecnico(rs.getInt("idTecnico"));
        s.setIdEstado(rs.getInt("idEstado"));
        s.setFallaReportada(rs.getString("fallaReportada"));
        s.setFechaIngreso(rs.getTimestamp("fechaIngreso"));
        s.setFechaEntrega(rs.getTimestamp("fechaEntrega"));
        s.setNombreCliente(rs.getString("clienteNombres") + " " + rs.getString("clienteApellidos"));
        s.setDocumentoCliente(rs.getString("clienteDocumento"));
        s.setNombreTecnico(rs.getString("tecnicoNombres") + " " + rs.getString("tecnicoApellidos"));
        s.setNombreEstado(rs.getString("estadoNombre"));
        s.setTipoEquipo(rs.getString("equipoTipo"));
        s.setMarca(rs.getString("equipoMarca"));
        s.setModelo(rs.getString("equipoModelo"));
        s.setSerie(rs.getString("equipoSerie"));
        s.setDescripcionDiagnostico(rs.getString("diagDescripcion"));
        s.setAccionRealizada(rs.getString("diagAccion"));
        s.setFechaDiagnostico(rs.getTimestamp("diagFecha"));
        return s;
    }
}
