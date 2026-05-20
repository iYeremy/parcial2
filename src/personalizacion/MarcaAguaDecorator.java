package personalizacion;

import reportes.Reporte;

public class MarcaAguaDecorator extends ReporteDecorador {
    public MarcaAguaDecorator(Reporte reporte) {
        super(reporte);
    }

    @Override
    public String generarContenido() {
        return reporte.generarContenido() + " + Marca de Agua";
    }

    @Override
    public void imprimir() {
        System.out.println(generarContenido());
    }
}
