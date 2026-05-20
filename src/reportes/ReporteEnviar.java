package reportes;

public class ReporteEnviar {
    public void enviarReporte(String tipoReporte) {
        Reporte reporte = ReporteFactory.crearReporte(tipoReporte);
        reporte.imprimir();
    }
}
