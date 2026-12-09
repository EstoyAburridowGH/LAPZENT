package factory;

import modelo.MySQLClienteDAO;
import modelo.MySQLEquipoDAO;
import modelo.MySQLEstadoAtencionDAO;
import modelo.MySQLRolDAO;
import modelo.MySQLServicioDAO;
import modelo.MySQLUsuarioDAO;
import interfaces.ClienteDAO;
import interfaces.EquipoDAO;
import interfaces.EstadoAtencionDAO;
import interfaces.RolDAO;
import interfaces.ServicioDAO;
import interfaces.UsuarioDAO;

public class DAOFactory {

    public static final int MYSQL = 1;

    private static final DAOFactory INSTANCIA = new DAOFactory();

    private DAOFactory() {
    }

    public static DAOFactory getDAOFactory(int tipo) {
        if (tipo != MYSQL) {
            throw new IllegalArgumentException("Motor de base de datos no soportado: " + tipo);
        }
        return INSTANCIA;
    }

    public UsuarioDAO getUsuarioDAO() {
        return new MySQLUsuarioDAO();
    }

    public RolDAO getRolDAO() {
        return new MySQLRolDAO();
    }

    public ClienteDAO getClienteDAO() {
        return new MySQLClienteDAO();
    }

    public EquipoDAO getEquipoDAO() {
        return new MySQLEquipoDAO();
    }

    public ServicioDAO getServicioDAO() {
        return new MySQLServicioDAO();
    }

    public EstadoAtencionDAO getEstadoAtencionDAO() {
        return new MySQLEstadoAtencionDAO();
    }
}
