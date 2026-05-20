package personalizacion;

import reportes.Reporte;

public class EncabezadoDecorator extends ReporteDecorador {
    public EncabezadoDecorator(Reporte reporte) {
        super(reporte);
    }

    @Override
    public String generarContenido() {
        return reporte.generarContenido() + " + Encabezado Personalizado";
    }

    @Override
    public void imprimir() {
        System.out.println(generarContenido());
    }
}
