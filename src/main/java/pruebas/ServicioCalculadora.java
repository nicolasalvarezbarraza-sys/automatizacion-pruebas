
package pruebas;

public class ServicioCalculadora {

    private Calculadora calculadora;

    public ServicioCalculadora() {
        this.calculadora = new Calculadora();
    }

    public int realizarSuma(int numero1, int numero2) {
        return calculadora.sumar(numero1, numero2);
    }

    public int realizarMultiplicacion(int numero1, int numero2) {
        return calculadora.multiplicar(numero1, numero2);
    }
}
 
