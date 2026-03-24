package Services;

import java.util.ArrayList;
import java.util.List;

import Models.Producto;
import Models.ResultadoDescuento;
import Strategies.DescuentoFijo;
import Strategies.DescuentoPorcentaje;
import Strategies.DescuentoStrategy;
import Strategies.DescuentoTemporada;
import Strategies.SinDescuento;

public class TiendaService {

    public List<ResultadoDescuento> obtenerResultadosDescuento() {
        List<ResultadoDescuento> resultados = new ArrayList<>();

        Producto laptop = new Producto("Laptop Gamer", 1500.00);
        Producto camisa = new Producto("Camisa de Algodón", 50.00);

        resultados.add(aplicarDescuento(laptop, new DescuentoPorcentaje(20), "Descuento 20%"));
        resultados.add(aplicarDescuento(laptop, new DescuentoFijo(200), "Descuento Fijo $200"));
        resultados.add(aplicarDescuento(laptop, new SinDescuento(), "Sin Descuento"));
        resultados.add(aplicarDescuento(camisa, new DescuentoTemporada(), "Descuento Temporada"));

        return resultados;
    }

    private ResultadoDescuento aplicarDescuento(
            Producto producto,
            DescuentoStrategy estrategia,
            String tipoDescuento) {
        producto.setEstrategiaDescuento(estrategia);

        return new ResultadoDescuento(
                producto.getNombre(),
                producto.getPrecioBase(),
                tipoDescuento,
                producto.calcularPrecioFinal());
    }
}