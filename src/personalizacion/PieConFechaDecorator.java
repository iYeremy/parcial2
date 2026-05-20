package personalizacion;

import reportes.Reporte;

public class PieConFechaDecorator extends ReporteDecorador {
    
	public PieConFechaDecorator(Reporte reporte) {
		super(reporte); 
	}

	@Override
	public void generarContenido(String contenido){
		return reporte.generarContenido(contenido) + " -Este reporte tiene pie de pagina con fecha.";
	}
	
}



