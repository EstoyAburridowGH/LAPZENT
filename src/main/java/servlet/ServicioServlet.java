package servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import entidades.Diagnostico;
import entidades.EstadoAtencion;
import entidades.Servicio;
import interfaces.ClienteDAO;
import interfaces.EquipoDAO;
import interfaces.EstadoAtencionDAO;
import interfaces.ServicioDAO;
import interfaces.UsuarioDAO;
import factory.DAOFactory;
import utils.Sesion;
import utils.Validador;

@WebServlet("/servicio")
public class ServicioServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final DAOFactory factory = DAOFactory.getDAOFactory(DAOFactory.MYSQL);

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String tipo = Validador.limpiar(request.getParameter("type"));
        if (!"detalle".equals(tipo) && !Sesion.puedeGestionar(request)) {
            request.getRequestDispatcher("/comun/acceso_denegado.jsp").forward(request, response);
            return;
        }
        try {
            switch (tipo) {
                case "detalle":
                    mostrarDetalle(request, response);
                    break;
                default:
                    cargarFormulario(request);
                    request.getRequestDispatcher("/servicio/nuevo.jsp").forward(request, response);
            }
        } catch (RuntimeException e) {
            request.setAttribute("error", "Error al acceder al servicio: " + e.getMessage());
            cargarFormulario(request);
            request.getRequestDispatcher("/servicio/nuevo.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = Validador.limpiar(request.getParameter("accion"));
        if ("estado".equals(accion)) {
            cambiarEstado(request, response);
            return;
        }
        if (!Sesion.puedeGestionar(request)) {
            request.getRequestDispatcher("/comun/acceso_denegado.jsp").forward(request, response);
            return;
        }

        Servicio servicio = new Servicio();
        servicio.setIdEquipo(Validador.entero(request.getParameter("idEquipo"), 0));
        servicio.setIdTecnico(Validador.entero(request.getParameter("idTecnico"), 0));
        servicio.setFallaReportada(Validador.limpiar(request.getParameter("fallaReportada")));

        Diagnostico diagnostico = new Diagnostico();
        diagnostico.setDescripcion(Validador.limpiar(request.getParameter("descripcion")));
        diagnostico.setAccionRealizada(Validador.limpiar(request.getParameter("accionRealizada")));

        String error = validar(servicio, diagnostico);
        try {
            ServicioDAO dao = factory.getServicioDAO();
            if (error == null) {
                List<EstadoAtencion> estados = factory.getEstadoAtencionDAO().listar();
                if (estados.isEmpty()) {
                    error = "No hay estados de atencion configurados.";
                } else {
                    servicio.setIdEstado(estados.get(0).getIdEstado());
                }
            }

            if (error != null) {
                request.setAttribute("error", error);
                cargarFormulario(request);
                request.getRequestDispatcher("/servicio/nuevo.jsp").forward(request, response);
                return;
            }

            int idServicio = dao.registrarServicioTransaccional(servicio, diagnostico);
            flash(request, "Servicio N° " + idServicio + " registrado con su diagnostico inicial.");
            response.sendRedirect(request.getContextPath() + "/servicio?type=detalle&id=" + idServicio);
        } catch (Exception e) {
            request.setAttribute("error", "No se pudo registrar el servicio: " + e.getMessage());
            cargarFormulario(request);
            request.getRequestDispatcher("/servicio/nuevo.jsp").forward(request, response);
        }
    }

    private void mostrarDetalle(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Validador.entero(request.getParameter("id"), 0);
        Servicio servicio = factory.getServicioDAO().buscar(id);
        if (servicio == null) {
            flash(request, "El servicio solicitado no existe.");
            response.sendRedirect(request.getContextPath() + "/consulta?type=consulta");
            return;
        }
        if (Sesion.esTecnico(request)
                && servicio.getIdTecnico() != Sesion.actual(request).getIdUsuario()) {
            request.getRequestDispatcher("/comun/acceso_denegado.jsp").forward(request, response);
            return;
        }
        request.setAttribute("servicio", servicio);
        request.setAttribute("estados", factory.getEstadoAtencionDAO().listar());
        request.getRequestDispatcher("/servicio/detalle.jsp").forward(request, response);
    }

    private void cambiarEstado(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        int idServicio = Validador.entero(request.getParameter("idServicio"), 0);
        int idEstado = Validador.entero(request.getParameter("idEstado"), 0);
        try {
            if (idServicio > 0 && idEstado > 0) {
                Servicio servicio = factory.getServicioDAO().buscar(idServicio);
                if (servicio == null) {
                    flash(request, "El servicio solicitado no existe.");
                } else if (Sesion.esTecnico(request)
                        && servicio.getIdTecnico() != Sesion.actual(request).getIdUsuario()) {
                    flash(request, "Solo puede cambiar el estado de sus propios servicios.");
                } else {
                    factory.getServicioDAO().actualizarEstado(idServicio, idEstado);
                    flash(request, "Estado del servicio actualizado.");
                }
            }
        } catch (RuntimeException e) {
            flash(request, "No se pudo cambiar el estado: " + e.getMessage());
        }
        response.sendRedirect(request.getContextPath()
                + "/servicio?type=detalle&id=" + idServicio);
    }

    private void cargarFormulario(HttpServletRequest request) {
        ClienteDAO clienteDAO = factory.getClienteDAO();
        UsuarioDAO usuarioDAO = factory.getUsuarioDAO();
        EquipoDAO equipoDAO = factory.getEquipoDAO();
        EstadoAtencionDAO estadoDAO = factory.getEstadoAtencionDAO();

        request.setAttribute("clientes", clienteDAO.listar());
        request.setAttribute("tecnicos", usuarioDAO.listarTecnicos());
        request.setAttribute("equipos", equipoDAO.listar());
        List<EstadoAtencion> estados = estadoDAO.listar();
        request.setAttribute("estadoInicial", estados.isEmpty() ? "Recibido" : estados.get(0).getNombre());
    }

    private String validar(Servicio servicio, Diagnostico diagnostico) {
        if (servicio.getIdEquipo() <= 0) {
            return "Debe seleccionar el equipo.";
        }
        if (servicio.getIdTecnico() <= 0) {
            return "Debe seleccionar el tecnico responsable.";
        }
        if (Validador.vacio(servicio.getFallaReportada())) {
            return "La falla reportada es obligatoria.";
        }
        if (Validador.vacio(diagnostico.getDescripcion())) {
            return "El diagnostico inicial es obligatorio.";
        }
        return null;
    }

    private void flash(HttpServletRequest request, String mensaje) {
        HttpSession sesion = request.getSession(true);
        sesion.setAttribute("msg", mensaje);
    }
}
