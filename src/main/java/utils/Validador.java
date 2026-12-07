package utils;

import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;

public class Validador {

    private Validador() {
    }

    public static boolean vacio(String s) {
        return s == null || s.trim().isEmpty();
    }

    public static String limpiar(String s) {
        return s == null ? "" : s.trim();
    }

    public static int entero(String s, int defecto) {
        try {
            return Integer.parseInt(limpiar(s));
        } catch (NumberFormatException e) {
            return defecto;
        }
    }

    public static Integer enteroOpcional(String s) {
        try {
            String valor = limpiar(s);
            return valor.isEmpty() ? null : Integer.valueOf(valor);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public static Date fecha(String s) {
        try {
            String valor = limpiar(s);
            return valor.isEmpty() ? null
                    : new Date(new SimpleDateFormat("yyyy-MM-dd").parse(valor).getTime());
        } catch (ParseException e) {
            return null;
        }
    }

    public static boolean correo(String s) {
        return !vacio(s) && s.matches("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$");
    }

    public static String json(String s) {
        if (s == null) {
            return "";
        }
        return s.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", " ")
                .replace("\r", " ");
    }
}
