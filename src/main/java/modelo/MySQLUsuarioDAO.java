package modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import entidades.Usuario;
import interfaces.UsuarioDAO;
import utils.MySQLConnection;
import utils.Validador;

public class MySQLUsuarioDAO implements UsuarioDAO {

    private static final String SELECT_BASE =
            "SELECT u.idUsuario, u.usuario, u.clave, u.nombres, u.apellidos, u.idRol, u.estado, "
            + "r.nombre AS nombreRol "
            + "FROM Usuario u INNER JOIN Rol r ON r.idRol = u.idRol ";

    @Override
    public List<Usuario> listar() {
        List<Usuario> lista = new ArrayList<>();
        String sql = SELECT_BASE + "ORDER BY u.estado, u.apellidos, u.nombres";
        try (Connection cn = MySQLConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapear(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al listar usuarios: " + e.getMessage(), e);
        }
        return lista;
    }

    @Override
    public List<Usuario> listarTecnicos() {
        List<Usuario> lista = new ArrayList<>();
        String sql = SELECT_BASE + "WHERE u.estado = 'A' AND r.nombre = 'Tecnico' "
                + "ORDER BY u.apellidos, u.nombres";
        try (Connection cn = MySQLConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapear(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al listar tecnicos: " + e.getMessage(), e);
        }
        return lista;
    }

    @Override
    public Usuario buscar(int id) {
        String sql = SELECT_BASE + "WHERE u.idUsuario = ?";
        try (Connection cn = MySQLConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapear(rs);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar usuario: " + e.getMessage(), e);
        }
        return null;
    }

    @Override
    public Usuario buscarPorUsuario(String usuario) {
        String sql = SELECT_BASE + "WHERE u.usuario = ?";
        try (Connection cn = MySQLConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, usuario);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapear(rs);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al validar usuario: " + e.getMessage(), e);
        }
        return null;
    }

    @Override
    public int registrar(Usuario obj) {
        String sql = "INSERT INTO Usuario (usuario, clave, nombres, apellidos, idRol, estado) "
                + "VALUES (?, ?, ?, ?, ?, 'A')";
        try (Connection cn = MySQLConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, obj.getUsuario());
            ps.setString(2, obj.getClave());
            ps.setString(3, obj.getNombres());
            ps.setString(4, obj.getApellidos());
            ps.setInt(5, obj.getIdRol());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    obj.setIdUsuario(rs.getInt(1));
                }
            }
            return obj.getIdUsuario();
        } catch (SQLException e) {
            throw new RuntimeException("Error al registrar usuario: " + e.getMessage(), e);
        }
    }

    @Override
    public int actualizar(Usuario obj) {
        boolean cambiaClave = !Validador.vacio(obj.getClave());
        String sql = "UPDATE Usuario SET usuario = ?, nombres = ?, apellidos = ?, idRol = ?, estado = ?"
                + (cambiaClave ? ", clave = ?" : "") + " WHERE idUsuario = ?";
        try (Connection cn = MySQLConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            int i = 1;
            ps.setString(i++, obj.getUsuario());
            ps.setString(i++, obj.getNombres());
            ps.setString(i++, obj.getApellidos());
            ps.setInt(i++, obj.getIdRol());
            ps.setString(i++, obj.getEstado());
            if (cambiaClave) {
                ps.setString(i++, obj.getClave());
            }
            ps.setInt(i, obj.getIdUsuario());
            return ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar usuario: " + e.getMessage(), e);
        }
    }

    @Override
    public int eliminar(int id) {
        String sql = "UPDATE Usuario SET estado = 'I' WHERE idUsuario = ?";
        try (Connection cn = MySQLConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al dar de baja al usuario: " + e.getMessage(), e);
        }
    }

    @Override
    public boolean existeUsuario(String usuario, int idExcluir) {
        String sql = "SELECT COUNT(*) FROM Usuario WHERE usuario = ? AND idUsuario <> ?";
        try (Connection cn = MySQLConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, usuario);
            ps.setInt(2, idExcluir);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al validar usuario: " + e.getMessage(), e);
        }
    }

    @Override
    public int contarServicios(int idTecnico) {
        String sql = "SELECT COUNT(*) FROM Servicio WHERE idTecnico = ?";
        try (Connection cn = MySQLConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, idTecnico);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al contar servicios del tecnico: " + e.getMessage(), e);
        }
    }

    @Override
    public int contarAdministradoresActivos() {
        String sql = "SELECT COUNT(*) FROM Usuario u INNER JOIN Rol r ON r.idRol = u.idRol "
                + "WHERE u.estado = 'A' AND r.nombre = 'Administrador'";
        try (Connection cn = MySQLConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            return rs.next() ? rs.getInt(1) : 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error al contar administradores: " + e.getMessage(), e);
        }
    }

    private Usuario mapear(ResultSet rs) throws SQLException {
        Usuario u = new Usuario();
        u.setIdUsuario(rs.getInt("idUsuario"));
        u.setUsuario(rs.getString("usuario"));
        u.setClave(rs.getString("clave"));
        u.setNombres(rs.getString("nombres"));
        u.setApellidos(rs.getString("apellidos"));
        u.setIdRol(rs.getInt("idRol"));
        u.setEstado(rs.getString("estado"));
        u.setNombreRol(rs.getString("nombreRol"));
        return u;
    }
}
