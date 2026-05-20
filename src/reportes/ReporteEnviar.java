package reportes;

public class ReporteEnviar {
    ReporteFactory reporteFactory;

    public ReporteEnviar(ReporteFactory reporteFactory){
        this.reporteFactory = reporteFactory;
    }

    public Reporte enviarReporte(String tipoReporte, String contenido){
        
        Reporte reporte;
        reporte = reporteFactory.creaReporte(tipoReporte);
        reporte.generarContenido(contenido);

        return reporte;
    }
}
