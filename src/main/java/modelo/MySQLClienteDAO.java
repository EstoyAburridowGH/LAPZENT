package modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import entidades.Cliente;
import interfaces.ClienteDAO;
import utils.MySQLConnection;

public class MySQLClienteDAO implements ClienteDAO {

    private static final String SELECT_BASE =
            "SELECT c.idCliente, c.documento, c.nombres, c.apellidos, c.telefono, c.correo, c.estado, "
            + "(SELECT COUNT(*) FROM Equipo e WHERE e.idCliente = c.idCliente) AS totalEquipos "
            + "FROM Cliente c ";

    @Override
    public List<Cliente> listar() {
        List<Cliente> lista = new ArrayList<>();
        String sql = SELECT_BASE + "ORDER BY c.estado, c.apellidos, c.nombres";
        try (Connection cn = MySQLConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapear(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al listar clientes: " + e.getMessage(), e);
        }
        return lista;
    }

    @Override
    public Cliente buscar(int id) {
        String sql = SELECT_BASE + "WHERE c.idCliente = ?";
        try (Connection cn = MySQLConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapear(rs);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar cliente: " + e.getMessage(), e);
        }
        return null;
    }

    @Override
    public int registrar(Cliente obj) {
        String sql = "INSERT INTO Cliente (documento, nombres, apellidos, telefono, correo, estado) "
                + "VALUES (?, ?, ?, ?, ?, 'A')";
        try (Connection cn = MySQLConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, obj.getDocumento());
            ps.setString(2, obj.getNombres());
            ps.setString(3, obj.getApellidos());
            ps.setString(4, obj.getTelefono());
            ps.setString(5, obj.getCorreo());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    obj.setIdCliente(rs.getInt(1));
                }
            }
            return obj.getIdCliente();
        } catch (SQLException e) {
            throw new RuntimeException("Error al registrar cliente: " + e.getMessage(), e);
        }
    }

    @Override
    public int actualizar(Cliente obj) {
        String sql = "UPDATE Cliente SET documento = ?, nombres = ?, apellidos = ?, "
                + "telefono = ?, correo = ?, estado = ? WHERE idCliente = ?";
        try (Connection cn = MySQLConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, obj.getDocumento());
            ps.setString(2, obj.getNombres());
            ps.setString(3, obj.getApellidos());
            ps.setString(4, obj.getTelefono());
            ps.setString(5, obj.getCorreo());
            ps.setString(6, obj.getEstado());
            ps.setInt(7, obj.getIdCliente());
            return ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar cliente: " + e.getMessage(), e);
        }
    }

    @Override
    public int eliminar(int id) {
        String sql = "UPDATE Cliente SET estado = 'I' WHERE idCliente = ?";
        try (Connection cn = MySQLConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al dar de baja al cliente: " + e.getMessage(), e);
        }
    }

    @Override
    public boolean existeDocumento(String documento, int idExcluir) {
        String sql = "SELECT COUNT(*) FROM Cliente WHERE documento = ? AND idCliente <> ?";
        try (Connection cn = MySQLConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, documento);
            ps.setInt(2, idExcluir);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al validar documento: " + e.getMessage(), e);
        }
    }

    @Override
    public int contarEquipos(int idCliente) {
        String sql = "SELECT COUNT(*) FROM Equipo WHERE idCliente = ?";
        try (Connection cn = MySQLConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, idCliente);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al contar equipos: " + e.getMessage(), e);
        }
    }

    private Cliente mapear(ResultSet rs) throws SQLException {
        Cliente c = new Cliente();
        c.setIdCliente(rs.getInt("idCliente"));
        c.setDocumento(rs.getString("documento"));
        c.setNombres(rs.getString("nombres"));
        c.setApellidos(rs.getString("apellidos"));
        c.setTelefono(rs.getString("telefono"));
        c.setCorreo(rs.getString("correo"));
        c.setEstado(rs.getString("estado"));
        c.setTotalEquipos(rs.getInt("totalEquipos"));
        return c;
    }
}
