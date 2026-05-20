package reportes;

public class ReporteFactory {
    public static Reporte crearReporte(String tipo) {
        switch (tipo.toLowerCase()) {
            case "html":
                return new ReporteHTML();
            case "excel":
                return new ReporteExcel();
            case "pdf":
                return new ReportePDF();
            default:
                throw new IllegalArgumentException("Tipo desconocido: " + tipo);
        }
    }
}
