package servlet;

import java.io.IOException;
import java.sql.Date;
import java.time.LocalDate;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import entidades.Usuario;
import factory.DAOFactory;
import utils.Sesion;
import utils.Validador;

@WebServlet("/reporte")
public class ReporteServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final DAOFactory factory = DAOFactory.getDAOFactory(DAOFactory.MYSQL);

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String tipo = Validador.limpiar(request.getParameter("type"));
        try {
            if ("porTecnico".equals(tipo)) {
                porTecnico(request, response);
            } else {
                porEstado(request, response);
            }
        } catch (RuntimeException e) {
            request.setAttribute("error", "Error al generar el reporte: " + e.getMessage());
            request.getRequestDispatcher("/reporte/por_estado.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }

    private void porEstado(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (!Sesion.esAdministrador(request)) {
            request.getRequestDispatcher("/comun/acceso_denegado.jsp").forward(request, response);
            return;
        }

        Date desde = Validador.fecha(request.getParameter("desde"));
        Date hasta = Validador.fecha(request.getParameter("hasta"));
        Date inicioMes = Date.valueOf(LocalDate.now().withDayOfMonth(1));
        Date hoy = Date.valueOf(LocalDate.now());
        if (desde == null) {
            desde = inicioMes;
        }
        if (hasta == null) {
            hasta = hoy;
        }
        Integer idEstado = Validador.enteroOpcional(request.getParameter("idEstado"));

        if (desde.after(hasta)) {
            request.setAttribute("error", "La fecha final no puede ser anterior a la inicial.");
            request.setAttribute("resumen", java.util.Collections.emptyList());
            request.setAttribute("detalle", java.util.Collections.emptyList());
        } else {
            request.setAttribute("resumen",
                    factory.getServicioDAO().resumenPorEstado(desde, hasta, idEstado));
            request.setAttribute("detalle",
                    factory.getServicioDAO().detalleReporte(desde, hasta, idEstado));
        }

        request.setAttribute("estados", factory.getEstadoAtencionDAO().listar());
        request.setAttribute("filtroEstado", idEstado);
        request.setAttribute("desde", desde.toString());
        request.setAttribute("hasta", hasta.toString());
        request.getRequestDispatcher("/reporte/por_estado.jsp").forward(request, response);
    }

    private void porTecnico(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Usuario actual = Sesion.actual(request);
        Integer idTecnico = Validador.enteroOpcional(request.getParameter("idTecnico"));
        if (actual != null && !Sesion.esAdministrador(request)) {
            idTecnico = actual.getIdUsuario();
        }

        Date desde = Validador.fecha(request.getParameter("desde"));
        Date hasta = Validador.fecha(request.getParameter("hasta"));
        if (desde == null) {
            desde = Date.valueOf(LocalDate.now().withDayOfMonth(1));
        }
        if (hasta == null) {
            hasta = Date.valueOf(LocalDate.now());
        }

        if (desde.after(hasta)) {
            request.setAttribute("error", "La fecha final no puede ser anterior a la inicial.");
            request.setAttribute("carga", java.util.Collections.emptyList());
        } else {
            request.setAttribute("carga",
                    factory.getServicioDAO().cargaPorTecnico(desde, hasta, idTecnico));
        }

        request.setAttribute("tecnicos", factory.getUsuarioDAO().listarTecnicos());
        request.setAttribute("filtroTecnico", idTecnico);
        request.setAttribute("desde", desde.toString());
        request.setAttribute("hasta", hasta.toString());
        request.getRequestDispatcher("/reporte/por_tecnico.jsp").forward(request, response);
    }
}
