package servlet;

import java.io.IOException;
import java.sql.Date;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import entidades.Equipo;
import entidades.Servicio;
import entidades.Usuario;
import factory.DAOFactory;
import utils.Sesion;
import utils.Validador;

@WebServlet("/consulta")
public class ConsultaServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final DAOFactory factory = DAOFactory.getDAOFactory(DAOFactory.MYSQL);

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String tipo = Validador.limpiar(request.getParameter("type"));
        try {
            if ("historial".equals(tipo)) {
                historial(request, response);
            } else if ("detalle".equals(tipo)) {
                detalle(request, response);
            } else {
                consulta(request, response);
            }
        } catch (RuntimeException e) {
            request.setAttribute("error", "Error en la consulta: " + e.getMessage());
            request.setAttribute("servicios", java.util.Collections.emptyList());
            request.getRequestDispatcher("/servicio/consulta.jsp").forward(request, response);
        }
    }

    private void consulta(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Integer idEstado = Validador.enteroOpcional(request.getParameter("idEstado"));
        Integer idTecnico = Validador.enteroOpcional(request.getParameter("idTecnico"));
        Integer idCliente = Validador.enteroOpcional(request.getParameter("idCliente"));
        Date desde = Validador.fecha(request.getParameter("desde"));
        Date hasta = Validador.fecha(request.getParameter("hasta"));

        Usuario actual = Sesion.actual(request);
        if (actual != null && "Tecnico".equals(actual.getNombreRol())) {
            idTecnico = actual.getIdUsuario();
        }

        if (desde != null && hasta != null && desde.after(hasta)) {
            request.setAttribute("error", "La fecha final no puede ser anterior a la inicial.");
            request.setAttribute("servicios", java.util.Collections.emptyList());
        } else {
            request.setAttribute("servicios",
                    factory.getServicioDAO().listarPorFiltros(idEstado, idTecnico, idCliente, desde, hasta));
        }

        request.setAttribute("estados", factory.getEstadoAtencionDAO().listar());
        request.setAttribute("tecnicos", factory.getUsuarioDAO().listarTecnicos());
        request.setAttribute("clientes", factory.getClienteDAO().listar());
        request.setAttribute("filtroEstado", idEstado);
        request.setAttribute("filtroTecnico", idTecnico);
        request.setAttribute("filtroCliente", idCliente);
        request.setAttribute("filtroDesde", request.getParameter("desde"));
        request.setAttribute("filtroHasta", request.getParameter("hasta"));
        request.getRequestDispatcher("/servicio/consulta.jsp").forward(request, response);
    }

    private void historial(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int idEquipo = Validador.entero(request.getParameter("idEquipo"), 0);
        Equipo equipo = null;
        List<Servicio> servicios = java.util.Collections.emptyList();

        if (idEquipo > 0) {
            equipo = factory.getEquipoDAO().buscar(idEquipo);
            if (equipo != null) {
                servicios = factory.getServicioDAO().historialPorEquipo(idEquipo);
            } else {
                request.setAttribute("error", "El equipo indicado no existe.");
            }
        }

        request.setAttribute("equipo", equipo);
        request.setAttribute("servicios", servicios);
        request.setAttribute("equipos", factory.getEquipoDAO().listar());
        request.getRequestDispatcher("/servicio/historial.jsp").forward(request, response);
    }

    private void detalle(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Validador.entero(request.getParameter("id"), 0);
        Servicio servicio = factory.getServicioDAO().buscar(id);
        if (servicio == null) {
            request.setAttribute("error", "El servicio indicado no existe.");
            consulta(request, response);
            return;
        }
        request.setAttribute("servicio", servicio);
        request.setAttribute("estados", factory.getEstadoAtencionDAO().listar());
        request.getRequestDispatcher("/servicio/detalle.jsp").forward(request, response);
    }
}
