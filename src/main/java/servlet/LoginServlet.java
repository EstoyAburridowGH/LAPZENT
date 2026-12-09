package servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import entidades.Usuario;
import interfaces.UsuarioDAO;
import factory.DAOFactory;
import utils.Sesion;
import utils.Validador;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private static final int MINUTOS_SESION = 30;

    private final DAOFactory factory = DAOFactory.getDAOFactory(DAOFactory.MYSQL);

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (Sesion.actual(request) != null) {
            response.sendRedirect(request.getContextPath() + "/principal.jsp");
            return;
        }
        request.getRequestDispatcher("/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String nombreUsuario = Validador.limpiar(request.getParameter("usuario"));
        String clave = Validador.limpiar(request.getParameter("clave"));

        if (Validador.vacio(nombreUsuario) || Validador.vacio(clave)) {
            error(request, response, "Ingrese el usuario y la clave.", nombreUsuario);
            return;
        }

        try {
            UsuarioDAO dao = factory.getUsuarioDAO();
            Usuario usuario = dao.buscarPorUsuario(nombreUsuario);

            if (usuario == null || !usuario.getClave().equals(clave)) {
                error(request, response, "Usuario o clave incorrectos.", nombreUsuario);
                return;
            }
            if (!usuario.isActivo()) {
                error(request, response, "El usuario se encuentra inactivo.", nombreUsuario);
                return;
            }

            HttpSession anterior = request.getSession(false);
            if (anterior != null) {
                anterior.invalidate();
            }
            HttpSession sesion = request.getSession(true);
            sesion.setAttribute(Sesion.ATRIBUTO_USUARIO, usuario);
            sesion.setMaxInactiveInterval(MINUTOS_SESION * 60);

            response.sendRedirect(request.getContextPath() + "/principal.jsp");
        } catch (RuntimeException e) {
            error(request, response,
                    "No se pudo validar el acceso. Revise la conexion a la base de datos.", nombreUsuario);
        }
    }

    private void error(HttpServletRequest request, HttpServletResponse response,
                       String mensaje, String nombreUsuario) throws ServletException, IOException {
        request.setAttribute("error", mensaje);
        request.setAttribute("usuarioIngresado", nombreUsuario);
        request.getRequestDispatcher("/login.jsp").forward(request, response);
    }
}
