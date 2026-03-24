package Models;

public class ResultadoDescuento {
    private final String nombreProducto;
    private final double precioBase;
    private final String tipoDescuento;
    private final double precioFinal;

    public ResultadoDescuento(
            String nombreProducto,
            double precioBase,
            String tipoDescuento,
            double precioFinal) {
        this.nombreProducto = nombreProducto;
        this.precioBase = precioBase;
        this.tipoDescuento = tipoDescuento;
        this.precioFinal = precioFinal;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public String getTipoDescuento() {
        return tipoDescuento;
    }

    public double getPrecioFinal() {
        return precioFinal;
    }
}