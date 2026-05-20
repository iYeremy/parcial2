package reportes;

public class ReporteHTML implements Reporte {
    @Override
    public String generarContenido() {
        return "Este es un reporte en HTML.";
    }

    @Override
    public void imprimir() {
        System.out.println(generarContenido());
    }
}
