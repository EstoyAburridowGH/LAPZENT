package listener;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

import utils.MySQLConnection;

@WebListener
public class AppContextListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent evento) {
        try {

            Class.forName("com.mysql.cj.jdbc.Driver");
            evento.getServletContext().log("LAPZENT iniciado: driver MySQL cargado.");
        } catch (ClassNotFoundException e) {
            evento.getServletContext().log(
                    "LAPZENT: no se encontro el driver MySQL en WEB-INF/lib.", e);
        }
        evento.getServletContext().setAttribute("appNombre", "LAPZENT");
        evento.getServletContext().setAttribute("appVersion", "1.0");
    }

    @Override
    public void contextDestroyed(ServletContextEvent evento) {
        evento.getServletContext().log("LAPZENT detenido.");
    }
}
