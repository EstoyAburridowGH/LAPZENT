package tag;

import java.io.IOException;

import javax.servlet.jsp.JspException;
import javax.servlet.jsp.tagext.SimpleTagSupport;

public class EstadoTag extends SimpleTagSupport {

    private String valor;

    public void setValor(String valor) {
        this.valor = valor;
    }

    @Override
    public void doTag() throws JspException, IOException {
        String estado = valor == null ? "" : valor;
        String clase;
        switch (estado) {
            case "Recibido":
                clase = "badge-secondary";
                break;
            case "En diagnostico":
                clase = "badge-info";
                break;
            case "En reparacion":
                clase = "badge-warning";
                break;
            case "Listo para entrega":
                clase = "badge-success";
                break;
            case "Entregado":
                clase = "badge-dark";
                break;
            default:
                clase = "badge-secondary";
        }
        getJspContext().getOut().print(
                "<span class=\"badge " + clase + "\">" + escapar(estado) + "</span>");
    }

    private String escapar(String texto) {
        return texto.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;");
    }
}
