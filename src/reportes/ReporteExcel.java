package reportes;

public class ReporteExcel implements Reporte{
	public String contenido;

	public void generarContenido(String contenido){
		this.contenido = contenido;
		imprimir();
	}

	public void imprimir(){
		System.out.println("Este es un reporte en Excel. Contenido: " + contenido);
	}

}
