package personalizacion;

import reportes.Reporte;

public class PieConFechaDecorator extends ReporteDecorador {
    public PieConFechaDecorator(Reporte reporte) {
        super(reporte);
    }

    @Override
    public String generarContenido() {
        return reporte.generarContenido() + " + Pie de página con fecha";
    }

    @Override
    public void imprimir() {
        System.out.println(generarContenido());
    }
}
