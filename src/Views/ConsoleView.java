package Views;

import Models.ResultadoDescuento;

public class ConsoleView {

    public void mostrarBienvenida() {
        System.out.println("========================================");
        System.out.println("     SISTEMA DE TIENDA");
        System.out.println("========================================");
        System.out.println();
    }

    public void mostrarResultado(ResultadoDescuento resultado) {
        System.out.println("Producto: " + resultado.getNombreProducto());
        System.out.println("Precio Base: $" + String.format("%.2f", resultado.getPrecioBase()));
        System.out.println("Descuento aplicado: " + resultado.getTipoDescuento());
        System.out.println("Precio Final: $" + String.format("%.2f", resultado.getPrecioFinal()));
    }

    public void mostrarSeparador() {
        System.out.println("----------------------------------------");
        System.out.println();
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public void mostrarError(String error) {
        System.out.println("ERROR: " + error);
    }
}
