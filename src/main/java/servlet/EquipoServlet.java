package servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import entidades.Equipo;
import interfaces.ClienteDAO;
import interfaces.EquipoDAO;
import factory.DAOFactory;
import utils.Validador;

@WebServlet("/equipo")
public class EquipoServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final DAOFactory factory = DAOFactory.getDAOFactory(DAOFactory.MYSQL);

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String tipo = Validador.limpiar(request.getParameter("type"));
        try {
            EquipoDAO dao = factory.getEquipoDAO();
            ClienteDAO clienteDAO = factory.getClienteDAO();
            switch (tipo) {
                case "nuevo":
                    request.setAttribute("equipo", new Equipo());
                    request.setAttribute("clientes", clienteDAO.listar());
                    request.getRequestDispatcher("/equipo/formulario.jsp").forward(request, response);
                    break;
                case "editar":
                    Equipo equipo = dao.buscar(Validador.entero(request.getParameter("id"), 0));
                    if (equipo == null) {
                        flash(request, "El equipo solicitado no existe.");
                        response.sendRedirect(request.getContextPath() + "/equipo?type=list");
                        return;
                    }
                    request.setAttribute("equipo", equipo);
                    request.setAttribute("clientes", clienteDAO.listar());
                    request.getRequestDispatcher("/equipo/formulario.jsp").forward(request, response);
                    break;
                case "eliminar":
                    int id = Validador.entero(request.getParameter("id"), 0);
                    if (id > 0) {
                        dao.eliminar(id);
                        flash(request, "Equipo dado de baja.");
                    }
                    response.sendRedirect(request.getContextPath() + "/equipo?type=list");
                    break;
                case "porCliente":
                    listarPorCliente(request, response, dao);
                    break;
                default:
                    request.setAttribute("equipos", dao.listar());
                    request.getRequestDispatcher("/equipo/listado.jsp").forward(request, response);
            }
        } catch (RuntimeException e) {
            request.setAttribute("error", "Error al acceder a equipos: " + e.getMessage());
            request.setAttribute("equipos", java.util.Collections.emptyList());
            request.getRequestDispatcher("/equipo/listado.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Validador.entero(request.getParameter("idEquipo"), 0);
        Equipo equipo = new Equipo();
        equipo.setIdEquipo(id);
        equipo.setIdCliente(Validador.entero(request.getParameter("idCliente"), 0));
        equipo.setTipo(Validador.limpiar(request.getParameter("tipo")));
        equipo.setMarca(Validador.limpiar(request.getParameter("marca")));
        equipo.setModelo(Validador.limpiar(request.getParameter("modelo")));
        equipo.setSerie(Validador.limpiar(request.getParameter("serie")));
        equipo.setEstado(Validador.limpiar(request.getParameter("estado")));
        if (Validador.vacio(equipo.getEstado())) {
            equipo.setEstado("A");
        }

        String error = validar(equipo);
        try {
            EquipoDAO dao = factory.getEquipoDAO();
            if (error == null && dao.existeSerie(equipo.getSerie(), id)) {
                error = "Ya existe un equipo con la serie " + equipo.getSerie() + ".";
            }
            if (error != null) {
                request.setAttribute("error", error);
                request.setAttribute("equipo", equipo);
                request.setAttribute("clientes", factory.getClienteDAO().listar());
                request.getRequestDispatcher("/equipo/formulario.jsp").forward(request, response);
                return;
            }

            if (id == 0) {
                dao.registrar(equipo);
                flash(request, "Equipo registrado correctamente.");
            } else {
                dao.actualizar(equipo);
                flash(request, "Equipo actualizado correctamente.");
            }
            response.sendRedirect(request.getContextPath() + "/equipo?type=list");
        } catch (RuntimeException e) {
            request.setAttribute("error", "No se pudo guardar el equipo: " + e.getMessage());
            request.setAttribute("equipo", equipo);
            request.setAttribute("clientes", factory.getClienteDAO().listar());
            request.getRequestDispatcher("/equipo/formulario.jsp").forward(request, response);
        }
    }

    private void listarPorCliente(HttpServletRequest request, HttpServletResponse response,
                                  EquipoDAO dao) throws IOException {
        int idCliente = Validador.entero(request.getParameter("idCliente"), 0);
        List<Equipo> equipos = idCliente > 0
                ? dao.listarPorCliente(idCliente)
                : java.util.Collections.emptyList();
        response.setContentType("application/json;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.print("[");
            for (int i = 0; i < equipos.size(); i++) {
                Equipo e = equipos.get(i);
                if (i > 0) {
                    out.print(",");
                }
                out.print("{\"id\":" + e.getIdEquipo()
                        + ",\"descripcion\":\"" + Validador.json(e.getDescripcion())
                        + "\",\"serie\":\"" + Validador.json(e.getSerie()) + "\"}");
            }
            out.print("]");
        }
    }

    private String validar(Equipo equipo) {
        if (equipo.getIdCliente() <= 0) {
            return "Debe seleccionar el cliente propietario.";
        }
        if (Validador.vacio(equipo.getTipo())) {
            return "El tipo de equipo es obligatorio.";
        }
        if (Validador.vacio(equipo.getMarca())) {
            return "La marca es obligatoria.";
        }
        return null;
    }

    private void flash(HttpServletRequest request, String mensaje) {
        HttpSession sesion = request.getSession(true);
        sesion.setAttribute("msg", mensaje);
    }
}
