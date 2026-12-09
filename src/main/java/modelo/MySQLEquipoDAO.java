package modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import entidades.Equipo;
import interfaces.EquipoDAO;
import utils.MySQLConnection;

public class MySQLEquipoDAO implements EquipoDAO {

    private static final String SELECT_BASE =
            "SELECT e.idEquipo, e.idCliente, e.tipo, e.marca, e.modelo, e.serie, e.estado, "
            + "CONCAT(c.nombres, ' ', c.apellidos) AS nombreCliente, c.documento AS documentoCliente "
            + "FROM Equipo e INNER JOIN Cliente c ON c.idCliente = e.idCliente ";

    @Override
    public List<Equipo> listar() {
        List<Equipo> lista = new ArrayList<>();
        String sql = SELECT_BASE + "ORDER BY e.estado, c.apellidos, e.marca, e.modelo";
        try (Connection cn = MySQLConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapear(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al listar equipos: " + e.getMessage(), e);
        }
        return lista;
    }

    @Override
    public List<Equipo> listarPorCliente(int idCliente) {
        List<Equipo> lista = new ArrayList<>();
        String sql = SELECT_BASE + "WHERE e.idCliente = ? AND e.estado = 'A' ORDER BY e.marca, e.modelo";
        try (Connection cn = MySQLConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, idCliente);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapear(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al listar equipos del cliente: " + e.getMessage(), e);
        }
        return lista;
    }

    @Override
    public Equipo buscar(int id) {
        String sql = SELECT_BASE + "WHERE e.idEquipo = ?";
        try (Connection cn = MySQLConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapear(rs);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar equipo: " + e.getMessage(), e);
        }
        return null;
    }

    @Override
    public int registrar(Equipo obj) {
        String sql = "INSERT INTO Equipo (idCliente, tipo, marca, modelo, serie, estado) "
                + "VALUES (?, ?, ?, ?, ?, 'A')";
        try (Connection cn = MySQLConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, obj.getIdCliente());
            ps.setString(2, obj.getTipo());
            ps.setString(3, obj.getMarca());
            ps.setString(4, obj.getModelo());
            ps.setString(5, obj.getSerie());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    obj.setIdEquipo(rs.getInt(1));
                }
            }
            return obj.getIdEquipo();
        } catch (SQLException e) {
            throw new RuntimeException("Error al registrar equipo: " + e.getMessage(), e);
        }
    }

    @Override
    public int actualizar(Equipo obj) {
        String sql = "UPDATE Equipo SET idCliente = ?, tipo = ?, marca = ?, modelo = ?, "
                + "serie = ?, estado = ? WHERE idEquipo = ?";
        try (Connection cn = MySQLConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, obj.getIdCliente());
            ps.setString(2, obj.getTipo());
            ps.setString(3, obj.getMarca());
            ps.setString(4, obj.getModelo());
            ps.setString(5, obj.getSerie());
            ps.setString(6, obj.getEstado());
            ps.setInt(7, obj.getIdEquipo());
            return ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar equipo: " + e.getMessage(), e);
        }
    }

    @Override
    public int eliminar(int id) {
        String sql = "UPDATE Equipo SET estado = 'I' WHERE idEquipo = ?";
        try (Connection cn = MySQLConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al dar de baja al equipo: " + e.getMessage(), e);
        }
    }

    @Override
    public boolean existeSerie(String serie, int idExcluir) {
        if (serie == null || serie.trim().isEmpty()) {
            return false;
        }
        String sql = "SELECT COUNT(*) FROM Equipo WHERE serie = ? AND idEquipo <> ?";
        try (Connection cn = MySQLConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, serie.trim());
            ps.setInt(2, idExcluir);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al validar serie: " + e.getMessage(), e);
        }
    }

    @Override
    public int contarServicios(int idEquipo) {
        String sql = "SELECT COUNT(*) FROM Servicio WHERE idEquipo = ?";
        try (Connection cn = MySQLConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, idEquipo);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al contar servicios del equipo: " + e.getMessage(), e);
        }
    }

    private Equipo mapear(ResultSet rs) throws SQLException {
        Equipo e = new Equipo();
        e.setIdEquipo(rs.getInt("idEquipo"));
        e.setIdCliente(rs.getInt("idCliente"));
        e.setTipo(rs.getString("tipo"));
        e.setMarca(rs.getString("marca"));
        e.setModelo(rs.getString("modelo"));
        e.setSerie(rs.getString("serie"));
        e.setEstado(rs.getString("estado"));
        e.setNombreCliente(rs.getString("nombreCliente"));
        e.setDocumentoCliente(rs.getString("documentoCliente"));
        return e;
    }
}
