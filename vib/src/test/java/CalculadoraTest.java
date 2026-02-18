import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import com.mycompany.vib.Calculadora;

public class CalculadoraTest {

    static private final Calculadora calc = new Calculadora();

    @Test
    void testSuma() {

        assertEquals(10, calc.suma(5, 5));

    }

    @Test
    void testResta() {

        assertEquals(0, calc.resta(5, 5));

    }

    @Test
    void testMultiplicacio() {

        assertEquals(25, calc.multiplicacio(5, 5));

    }

    @Test
    void testDivisio() {

        assertEquals(1, calc.divisio(5, 5));

    }

}