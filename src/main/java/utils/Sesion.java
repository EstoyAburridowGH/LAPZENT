package utils;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import entidades.Usuario;

public class Sesion {

    public static final String ATRIBUTO_USUARIO = "usuario";

    private Sesion() {
    }

    public static Usuario actual(HttpServletRequest request) {
        HttpSession sesion = request.getSession(false);
        return sesion == null ? null : (Usuario) sesion.getAttribute(ATRIBUTO_USUARIO);
    }

    public static boolean esRol(HttpServletRequest request, String rol) {
        Usuario u = actual(request);
        return u != null && rol.equals(u.getNombreRol());
    }

    public static boolean esAdministrador(HttpServletRequest request) {
        return esRol(request, "Administrador");
    }

    public static boolean esRecepcionista(HttpServletRequest request) {
        return esRol(request, "Recepcionista");
    }

    public static boolean esTecnico(HttpServletRequest request) {
        return esRol(request, "Tecnico");
    }

    public static boolean puedeGestionar(HttpServletRequest request) {
        return esAdministrador(request) || esRecepcionista(request);
    }
}
