package reportes;

public class ReportFactory{
	public static Reporte crearProducto(String tipo) {
        switch (tipo.toLowerCase()) {
            case "HTML":
                return new ReporteHTML();
            case "Excel":
                return new ReporteExcel();
            case "PDF":
                return new ReportePDF();
            default:
                throw new IllegalArgumentException("Tipo desconocido: " + tipo);
        }
    }
}
