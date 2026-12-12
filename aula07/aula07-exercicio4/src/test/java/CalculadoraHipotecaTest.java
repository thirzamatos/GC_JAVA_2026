import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.example.CalculadoraHipoteca;
import org.junit.jupiter.api.Test;

public class CalculadoraHipotecaTest {
    private final CalculadoraHipoteca calculadora = new CalculadoraHipoteca();

    @Test
    void deveCalcularParcelaComJuros() {
        double parcela = calculadora.calcularParcelaMensal(100000, 12, 10);
        assertEquals(1434.71, parcela, 0.01);
    }

    @Test
    void deveCalcularParcelaSemJuros() {
        assertEquals(1000.00,
                calculadora.calcularParcelaMensal(12000, 0, 1), 0.01);
    }

    @Test
    void deveRecusarEmprestimoInvalido() {
        assertThrows(IllegalArgumentException.class,
                () -> calculadora.calcularParcelaMensal(0, 10, 10));
    }

    @Test
    void deveRecusarPrazoInvalido() {
        assertThrows(IllegalArgumentException.class,
                () -> calculadora.calcularParcelaMensal(100000, 10, 0));
    }
}
