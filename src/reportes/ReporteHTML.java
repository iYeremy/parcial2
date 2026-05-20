package reportes;

public class ReporteHTML implements Reporte{
	public String contenido;

	public void generarContenido(String contenido){
		this.contenido = contenido;
		imprimir();
	}

	public void imprimir(){
		System.out.println("Este es un reporte en HTML. Contenido: " + contenido);
	}

}
