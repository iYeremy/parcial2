package personalizacion;

import reportes.Reporte;

public class EncabezadoDecorator extends ReporteDecorador {
    
	public EncabezadoDecorator(Reporte reporte) {
		super(reporte); 
	}

	@Override
	public void generarContenido(String contenido){
		return reporte.generarContenido(contenido) + " -Este reporte tiene encabezado.";
	}
}
