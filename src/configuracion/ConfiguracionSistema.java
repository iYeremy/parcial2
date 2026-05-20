package configuracion;

public class ConfiguracionSistema{
	private String directorioSalida;
	private String formatoPorDefecto;
	private boolean mostrarMarcaAgua;

	public ConfiguracionSistema(String directorioSalida, String formatoPorDefecto, boolean mostrarMarcaAgua){
		this.directorioSalida = directorioSalida;
		this.formatoPorDefecto = formatoPorDefecto;
		this.mostrarMarcaAgua = mostrarMarcaAgua;
	}

	    
	public static ConfiguracionSistema getInstancia(String directorioSalida, String formatoPorDefecto, boolean mostrarMarcaAgua) {
        if (instancia == null) {
            instancia = new ConfiguracionSistema(directorioSalida, formatoPorDefecto, mostrarMarcaAgua);
        }
        return instancia;
	}
}
