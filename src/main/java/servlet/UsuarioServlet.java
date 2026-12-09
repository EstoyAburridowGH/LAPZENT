package servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import entidades.Usuario;
import interfaces.RolDAO;
import interfaces.UsuarioDAO;
import factory.DAOFactory;
import utils.Sesion;
import utils.Validador;

@WebServlet("/usuario")
public class UsuarioServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final DAOFactory factory = DAOFactory.getDAOFactory(DAOFactory.MYSQL);

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String tipo = Validador.limpiar(request.getParameter("type"));
        try {
            UsuarioDAO dao = factory.getUsuarioDAO();
            RolDAO rolDAO = factory.getRolDAO();
            switch (tipo) {
                case "nuevo":
                    request.setAttribute("usuarioForm", new Usuario());
                    request.setAttribute("roles", rolDAO.listar());
                    request.getRequestDispatcher("/usuario/formulario.jsp").forward(request, response);
                    break;
                case "editar":
                    Usuario usuario = dao.buscar(Validador.entero(request.getParameter("id"), 0));
                    if (usuario == null) {
                        flash(request, "El usuario solicitado no existe.");
                        response.sendRedirect(request.getContextPath() + "/usuario?type=list");
                        return;
                    }
                    usuario.setClave("");
                    request.setAttribute("usuarioForm", usuario);
                    request.setAttribute("roles", rolDAO.listar());
                    request.getRequestDispatcher("/usuario/formulario.jsp").forward(request, response);
                    break;
                case "eliminar":
                    eliminar(request, response, dao);
                    break;
                default:
                    request.setAttribute("usuarios", dao.listar());
                    request.getRequestDispatcher("/usuario/listado.jsp").forward(request, response);
            }
        } catch (RuntimeException e) {
            request.setAttribute("error", "Error al acceder a usuarios: " + e.getMessage());
            request.setAttribute("usuarios", java.util.Collections.emptyList());
            request.getRequestDispatcher("/usuario/listado.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Validador.entero(request.getParameter("idUsuario"), 0);
        Usuario usuario = new Usuario();
        usuario.setIdUsuario(id);
        usuario.setUsuario(Validador.limpiar(request.getParameter("usuario")));
        usuario.setClave(Validador.limpiar(request.getParameter("clave")));
        usuario.setNombres(Validador.limpiar(request.getParameter("nombres")));
        usuario.setApellidos(Validador.limpiar(request.getParameter("apellidos")));
        usuario.setIdRol(Validador.entero(request.getParameter("idRol"), 0));
        usuario.setEstado(Validador.limpiar(request.getParameter("estado")));
        if (Validador.vacio(usuario.getEstado())) {
            usuario.setEstado("A");
        }

        try {
            UsuarioDAO dao = factory.getUsuarioDAO();
            String error = validar(usuario, id == 0);

            if (error == null && dao.existeUsuario(usuario.getUsuario(), id)) {
                error = "Ya existe el usuario " + usuario.getUsuario() + ".";
            }

            Usuario actual = id > 0 ? dao.buscar(id) : null;
            if (error == null && id > 0) {
                if (actual == null) {
                    error = "El usuario que intenta modificar ya no existe.";
                } else if (Validador.vacio(usuario.getClave())) {
                    usuario.setClave(actual.getClave());
                }
            }

            if (error == null && id > 0 && "Administrador".equals(actual.getNombreRol())
                    && (!"Administrador".equals(nombreRol(usuario.getIdRol())) || "I".equals(usuario.getEstado()))
                    && dao.contarAdministradoresActivos() <= 1) {
                error = "No se puede quitar ni desactivar al ultimo administrador.";
            }

            if (error != null) {
                request.setAttribute("error", error);
                request.setAttribute("usuarioForm", usuario);
                request.setAttribute("roles", factory.getRolDAO().listar());
                request.getRequestDispatcher("/usuario/formulario.jsp").forward(request, response);
                return;
            }

            if (id == 0) {
                dao.registrar(usuario);
                flash(request, "Usuario registrado correctamente.");
            } else {
                dao.actualizar(usuario);
                flash(request, "Usuario actualizado correctamente.");
            }
            response.sendRedirect(request.getContextPath() + "/usuario?type=list");
        } catch (RuntimeException e) {
            request.setAttribute("error", "No se pudo guardar el usuario: " + e.getMessage());
            request.setAttribute("usuarioForm", usuario);
            request.setAttribute("roles", factory.getRolDAO().listar());
            request.getRequestDispatcher("/usuario/formulario.jsp").forward(request, response);
        }
    }

    private void eliminar(HttpServletRequest request, HttpServletResponse response, UsuarioDAO dao)
            throws IOException {
        int id = Validador.entero(request.getParameter("id"), 0);
        Usuario actual = Sesion.actual(request);
        Usuario objetivo = dao.buscar(id);

        if (objetivo == null) {
            flash(request, "El usuario solicitado no existe.");
        } else if (actual != null && actual.getIdUsuario() == id) {
            flash(request, "No puede darse de baja a si mismo.");
        } else if ("Administrador".equals(objetivo.getNombreRol())
                && dao.contarAdministradoresActivos() <= 1) {
            flash(request, "No se puede dar de baja al ultimo administrador.");
        } else {
            dao.eliminar(id);
            flash(request, "Usuario dado de baja (inactivo).");
        }
        response.sendRedirect(request.getContextPath() + "/usuario?type=list");
    }

    private String validar(Usuario usuario, boolean esNuevo) {
        if (Validador.vacio(usuario.getUsuario())) {
            return "El nombre de usuario es obligatorio.";
        }
        if (esNuevo && Validador.vacio(usuario.getClave())) {
            return "La clave es obligatoria para un usuario nuevo.";
        }
        if (Validador.vacio(usuario.getNombres()) || Validador.vacio(usuario.getApellidos())) {
            return "Nombres y apellidos son obligatorios.";
        }
        if (usuario.getIdRol() <= 0) {
            return "Debe seleccionar un rol.";
        }
        return null;
    }

    private String nombreRol(int idRol) {
        try {
            entidades.Rol rol = factory.getRolDAO().buscar(idRol);
            return rol == null ? "" : rol.getNombre();
        } catch (RuntimeException e) {
            return "";
        }
    }

    private void flash(HttpServletRequest request, String mensaje) {
        HttpSession sesion = request.getSession(true);
        sesion.setAttribute("msg", mensaje);
    }
}
