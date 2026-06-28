import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes unitários para CalculadoraRecursiva.
 * Usa JUnit Jupiter (dependência declarada no pom.xml).
 */
class CalculadoraRecursivaTest {

    @Test
    void testPotenciaExponenteZero() {
        assertEquals(1.0, CalculadoraRecursiva.potencia(1.75, 0), 0.0001);
    }

    @Test
    void testPotenciaAlturaQuadrado() {
        // 1.75² = 3.0625 — base do cálculo do IMC
        assertEquals(3.0625, CalculadoraRecursiva.potencia(1.75, 2), 0.0001);
    }

    @Test
    void testPotenciaInteira() {
        assertEquals(8.0, CalculadoraRecursiva.potencia(2.0, 3), 0.0001);
    }

    @Test
    void testArredondar() {
        assertEquals(22.86, CalculadoraRecursiva.arredondar(22.857142, 2), 0.0001);
    }
}
