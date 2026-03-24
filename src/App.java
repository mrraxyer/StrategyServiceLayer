import Models.ResultadoDescuento;
import Services.TiendaService;
import Views.ConsoleView;

public class App {
    public static void main(String[] args) throws Exception {
        ConsoleView vista = new ConsoleView();
        TiendaService tiendaService = new TiendaService();

        vista.mostrarBienvenida();

        for (ResultadoDescuento resultado : tiendaService.obtenerResultadosDescuento()) {
            vista.mostrarResultado(resultado);
            vista.mostrarSeparador();
        }

        System.out.println("========================================");
    }
}
