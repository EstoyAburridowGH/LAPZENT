package modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import entidades.EstadoAtencion;
import interfaces.EstadoAtencionDAO;
import utils.MySQLConnection;

public class MySQLEstadoAtencionDAO implements EstadoAtencionDAO {

    @Override
    public List<EstadoAtencion> listar() {
        List<EstadoAtencion> lista = new ArrayList<>();
        String sql = "SELECT idEstado, nombre FROM EstadoAtencion ORDER BY idEstado";
        try (Connection cn = MySQLConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new EstadoAtencion(rs.getInt("idEstado"), rs.getString("nombre")));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al listar estados: " + e.getMessage(), e);
        }
        return lista;
    }

    @Override
    public EstadoAtencion buscar(int id) {
        String sql = "SELECT idEstado, nombre FROM EstadoAtencion WHERE idEstado = ?";
        try (Connection cn = MySQLConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new EstadoAtencion(rs.getInt("idEstado"), rs.getString("nombre"));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar estado: " + e.getMessage(), e);
        }
        return null;
    }
}
