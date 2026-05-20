package personalizacion;

import reportes.Reporte;

public class MarcaAguaDecorator extends ReporteDecorador {
    
	public MarcaAguaDecorator(Reporte reporte) {
		super(reporte); 
	}

	@Override
	public void generarContenido(String contenido){
		return reporte.generarContenido(contenido) + " -Este reporte tiene marca de agua.";
	}
}
