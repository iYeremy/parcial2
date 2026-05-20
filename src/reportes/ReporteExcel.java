package reportes;

public class ReporteExcel implements Reporte {
    @Override
    public String generarContenido() {
        return "Este es un reporte en Excel.";
    }

    @Override
    public void imprimir() {
        System.out.println(generarContenido());
    }
}
