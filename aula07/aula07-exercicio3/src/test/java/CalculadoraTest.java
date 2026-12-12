import org.example.Calculadora;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculadoraTest {
    private Calculadora calculadora;

    @BeforeEach
    void preparar() {
        calculadora = new Calculadora();
    }

    @Test
    void deveAdicionar() {
        assertEquals(8.0, calculadora.adicionar(5, 3));
    }

    @Test
    void deveSubtrair() {
        assertEquals(2.0, calculadora.subtrair(5, 3));
    }

    @Test
    void deveMultiplicar() {
        assertEquals(15.0, calculadora.multiplicar(5, 3));
    }

    @Test
    void deveDividir() {
        assertEquals(2.5, calculadora.dividir(5, 2));
    }

    @Test
    void naoDeveDividirPorZero() {
        assertThrows(ArithmeticException.class, () -> calculadora.dividir(5, 0));
    }

    @Test
    void deveCalcularRaizQuadrada() {
        assertEquals(3.0, calculadora.raizQuadrada(9));
    }

    @Test
    void naoDeveCalcularRaizDeNumeroNegativo() {
        assertThrows(IllegalArgumentException.class, () -> calculadora.raizQuadrada(-1));
    }

    @Test
    void deveCalcularPotencia() {
        assertEquals(8.0, calculadora.potencia(2, 3));
    }
}
