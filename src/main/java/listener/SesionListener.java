package listener;

import java.util.concurrent.atomic.AtomicInteger;

import javax.servlet.annotation.WebListener;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;

@WebListener
public class SesionListener implements HttpSessionListener {

    public static final String ATRIBUTO_CONTADOR = "sesionesActivas";

    @Override
    public void sessionCreated(HttpSessionEvent evento) {
        AtomicInteger contador = contador(evento);
        evento.getSession().getServletContext().log(
                "LAPZENT: sesion creada. Activas: " + contador.incrementAndGet());
    }

    @Override
    public void sessionDestroyed(HttpSessionEvent evento) {
        AtomicInteger contador = contador(evento);
        int activas = contador.decrementAndGet();
        if (activas < 0) {
            contador.set(0);
            activas = 0;
        }
        evento.getSession().getServletContext().log(
                "LAPZENT: sesion cerrada. Activas: " + activas);
    }

    private AtomicInteger contador(HttpSessionEvent evento) {
        Object valor = evento.getSession().getServletContext().getAttribute(ATRIBUTO_CONTADOR);
        if (valor instanceof AtomicInteger) {
            return (AtomicInteger) valor;
        }
        AtomicInteger nuevo = new AtomicInteger();
        evento.getSession().getServletContext().setAttribute(ATRIBUTO_CONTADOR, nuevo);
        return nuevo;
    }
}
