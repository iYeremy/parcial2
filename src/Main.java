import reportes.*;
import personalizacion.*;
import configuracion.ConfiguracionSistema;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Punto 1: ");
        System.out.print("Ingrese el tipo de reporte (PDF, Excel, HTML): ");
        String tipo = scanner.nextLine();
        
        
		Reporte reporte = ReporteFactory.crearReporte(tipo);
		System.out.println("Reporte base:");
		reporte.imprimir();

		System.out.println("\n--- Punto 2: ");
		System.out.println("Decorando el reporte con encabezado y marca de agua...");
		Reporte reporteDecorado = new EncabezadoDecorator(new MarcaAguaDecorator(reporte));
		reporteDecorado.imprimir();

		System.out.println("\nAgregando tambien pie de pagina con fecha...");
		Reporte reporteCompleto = new PieConFechaDecorator(reporteDecorado);
		reporteCompleto.imprimir();

		System.out.println("\n--- Punto 3: ");
		ConfiguracionSistema config = ConfiguracionSistema.getInstancia("/home/user/reportes", "PDF", true);
		System.out.println("Configuración obtenida:");
		System.out.println("Directorio de salida: " + config.getDirectorioSalida());
		System.out.println("Formato por defecto: " + config.getFormatoPorDefecto());
		System.out.println("Mostrar marca de agua: " + config.isMostrarMarcaAgua());

		ConfiguracionSistema config2 = ConfiguracionSistema.getInstancia("/test/dir", "HTML", false);
		System.out.println("\nIntentando obtener otra instancia :"); // debe ser la misma
		System.out.println("Directorio de salida : " + config2.getDirectorioSalida()); // debe ser el mismo
            
        scanner.close();
    }
}
