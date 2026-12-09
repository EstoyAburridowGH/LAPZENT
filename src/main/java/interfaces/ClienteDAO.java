package interfaces;

import java.util.List;

import entidades.Cliente;

public interface ClienteDAO {

    List<Cliente> listar();

    Cliente buscar(int id);

    int registrar(Cliente obj);

    int actualizar(Cliente obj);

    int eliminar(int id);

    boolean existeDocumento(String documento, int idExcluir);

    int contarEquipos(int idCliente);
}
