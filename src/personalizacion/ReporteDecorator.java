package personalizacion;

// el componente ya existe, es Reporte
import reportes.Reporte;

public abstract class ReporteDecorador implements Reporte {

    protected Reporte reporte;

    public ReporteDecorador(Reporte reporte) {
        this.reporte = reporte;
    }
	
	@Override
    public void generarContenido(String contenido) {
        return reporte.generarContenido(contenido);
    }

}
