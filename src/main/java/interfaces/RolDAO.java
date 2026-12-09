package interfaces;

import java.util.List;

import entidades.Rol;

public interface RolDAO {

    List<Rol> listar();

    Rol buscar(int id);
}
