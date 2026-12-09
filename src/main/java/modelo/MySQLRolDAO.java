package modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import entidades.Rol;
import interfaces.RolDAO;
import utils.MySQLConnection;

public class MySQLRolDAO implements RolDAO {

    @Override
    public List<Rol> listar() {
        List<Rol> lista = new ArrayList<>();
        String sql = "SELECT idRol, nombre FROM Rol ORDER BY idRol";
        try (Connection cn = MySQLConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Rol(rs.getInt("idRol"), rs.getString("nombre")));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al listar roles: " + e.getMessage(), e);
        }
        return lista;
    }

    @Override
    public Rol buscar(int id) {
        String sql = "SELECT idRol, nombre FROM Rol WHERE idRol = ?";
        try (Connection cn = MySQLConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Rol(rs.getInt("idRol"), rs.getString("nombre"));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar rol: " + e.getMessage(), e);
        }
        return null;
    }
}
