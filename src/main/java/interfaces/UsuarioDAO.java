package interfaces;

import java.util.List;

import entidades.Usuario;

public interface UsuarioDAO {

    List<Usuario> listar();

    List<Usuario> listarTecnicos();

    Usuario buscar(int id);

    Usuario buscarPorUsuario(String usuario);

    int registrar(Usuario obj);

    int actualizar(Usuario obj);

    int eliminar(int id);

    boolean existeUsuario(String usuario, int idExcluir);

    int contarServicios(int idTecnico);

    int contarAdministradoresActivos();
}
