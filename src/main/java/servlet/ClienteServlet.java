package servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import entidades.Cliente;
import interfaces.ClienteDAO;
import factory.DAOFactory;
import utils.Validador;

@WebServlet("/cliente")
public class ClienteServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final DAOFactory factory = DAOFactory.getDAOFactory(DAOFactory.MYSQL);

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String tipo = Validador.limpiar(request.getParameter("type"));
        try {
            ClienteDAO dao = factory.getClienteDAO();
            switch (tipo) {
                case "nuevo":
                    request.setAttribute("cliente", new Cliente());
                    request.getRequestDispatcher("/cliente/formulario.jsp").forward(request, response);
                    break;
                case "editar":
                    Cliente cliente = dao.buscar(Validador.entero(request.getParameter("id"), 0));
                    if (cliente == null) {
                        flash(request, "El cliente solicitado no existe.");
                        response.sendRedirect(request.getContextPath() + "/cliente?type=list");
                        return;
                    }
                    request.setAttribute("cliente", cliente);
                    request.getRequestDispatcher("/cliente/formulario.jsp").forward(request, response);
                    break;
                case "eliminar":
                    int id = Validador.entero(request.getParameter("id"), 0);
                    if (id > 0) {
                        dao.eliminar(id);
                        flash(request, "Cliente dado de baja.");
                    }
                    response.sendRedirect(request.getContextPath() + "/cliente?type=list");
                    break;
                default:
                    request.setAttribute("clientes", dao.listar());
                    request.getRequestDispatcher("/cliente/listado.jsp").forward(request, response);
            }
        } catch (RuntimeException e) {
            request.setAttribute("error", "Error al acceder a clientes: " + e.getMessage());
            request.setAttribute("clientes", java.util.Collections.emptyList());
            request.getRequestDispatcher("/cliente/listado.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Validador.entero(request.getParameter("idCliente"), 0);
        Cliente cliente = new Cliente();
        cliente.setIdCliente(id);
        cliente.setDocumento(Validador.limpiar(request.getParameter("documento")));
        cliente.setNombres(Validador.limpiar(request.getParameter("nombres")));
        cliente.setApellidos(Validador.limpiar(request.getParameter("apellidos")));
        cliente.setTelefono(Validador.limpiar(request.getParameter("telefono")));
        cliente.setCorreo(Validador.limpiar(request.getParameter("correo")));
        cliente.setEstado(Validador.limpiar(request.getParameter("estado")));
        if (Validador.vacio(cliente.getEstado())) {
            cliente.setEstado("A");
        }

        String error = validar(cliente);
        try {
            ClienteDAO dao = factory.getClienteDAO();
            if (error == null && dao.existeDocumento(cliente.getDocumento(), id)) {
                error = "Ya existe un cliente con el documento " + cliente.getDocumento() + ".";
            }
            if (error != null) {
                request.setAttribute("error", error);
                request.setAttribute("cliente", cliente);
                request.getRequestDispatcher("/cliente/formulario.jsp").forward(request, response);
                return;
            }

            if (id == 0) {
                dao.registrar(cliente);
                flash(request, "Cliente registrado correctamente.");
            } else {
                dao.actualizar(cliente);
                flash(request, "Cliente actualizado correctamente.");
            }
            response.sendRedirect(request.getContextPath() + "/cliente?type=list");
        } catch (RuntimeException e) {
            request.setAttribute("error", "No se pudo guardar el cliente: " + e.getMessage());
            request.setAttribute("cliente", cliente);
            request.getRequestDispatcher("/cliente/formulario.jsp").forward(request, response);
        }
    }

    private String validar(Cliente cliente) {
        if (Validador.vacio(cliente.getDocumento())) {
            return "El documento es obligatorio.";
        }
        if (Validador.vacio(cliente.getNombres())) {
            return "Los nombres son obligatorios.";
        }
        if (Validador.vacio(cliente.getApellidos())) {
            return "Los apellidos son obligatorios.";
        }
        if (!Validador.vacio(cliente.getCorreo()) && !Validador.correo(cliente.getCorreo())) {
            return "El correo no tiene un formato valido.";
        }
        return null;
    }

    private void flash(HttpServletRequest request, String mensaje) {
        HttpSession sesion = request.getSession(true);
        sesion.setAttribute("msg", mensaje);
    }
}
