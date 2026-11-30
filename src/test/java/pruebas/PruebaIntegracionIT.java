
package pruebas;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PruebaIntegracionIT {

    private final ServicioCalculadora servicio =
            new ServicioCalculadora();

    @Test
    public void verificarIntegracionSuma() {
        int resultado = servicio.realizarSuma(10, 5);

        assertEquals(15, resultado);
    }

    @Test
    public void verificarIntegracionMultiplicacion() {
        int resultado = servicio.realizarMultiplicacion(4, 5);

        assertEquals(20, resultado);
    }
}
 
