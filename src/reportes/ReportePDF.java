package reportes;

public class ReportePDF implements Reporte {
    @Override
    public String generarContenido() {
        return "Este es un reporte en PDF.";
    }

    @Override
    public void imprimir() {
        System.out.println(generarContenido());
    }
}
