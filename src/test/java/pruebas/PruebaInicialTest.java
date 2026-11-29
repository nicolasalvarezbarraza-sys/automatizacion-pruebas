
package pruebas;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PruebaInicialTest {

    @Test
    public void verificarSuma() {
        int numero1 = 10;
        int numero2 = 5;

        int resultado = numero1 + numero2;

        assertEquals(15, resultado);
    }
}
