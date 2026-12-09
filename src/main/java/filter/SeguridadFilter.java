package filter;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import entidades.Usuario;
import utils.Sesion;

@WebFilter("/*")
public class SeguridadFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) {

    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;
        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");

        String contexto = req.getContextPath();
        String ruta = req.getRequestURI().substring(contexto.length());

        if (esPublica(ruta)) {
            chain.doFilter(request, response);
            return;
        }

        Usuario usuario = Sesion.actual(req);
        if (usuario == null) {
            resp.sendRedirect(contexto + "/login");
            return;
        }

        if (!tienePermiso(ruta, usuario)) {
            req.getRequestDispatcher("/comun/acceso_denegado.jsp").forward(req, resp);
            return;
        }

        chain.doFilter(request, response);
    }

    private boolean esPublica(String ruta) {
        return ruta.isEmpty()
                || ruta.equals("/")
                || ruta.equals("/index.jsp")
                || ruta.equals("/login")
                || ruta.equals("/login.jsp")
                || ruta.equals("/favicon.ico")
                || ruta.startsWith("/css/")
                || ruta.startsWith("/js/")
                || ruta.startsWith("/img/");
    }

    private boolean tienePermiso(String ruta, Usuario usuario) {
        String rol = usuario.getNombreRol();
        if (ruta.startsWith("/usuario")) {
            return "Administrador".equals(rol);
        }
        if (ruta.startsWith("/reporte")) {
            return "Administrador".equals(rol) || "Tecnico".equals(rol);
        }
        if (ruta.startsWith("/cliente") || ruta.startsWith("/equipo")) {
            return "Administrador".equals(rol) || "Recepcionista".equals(rol);
        }
        return true;
    }

    @Override
    public void destroy() {

    }
}
